
/* Code OHNE METRIKEN!!!
package de.hochschulebochum.mqttrestservice.service;

// Importiert die Klassen für MQTT-Kommunikation (Paho-Client)
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

// Importiert SLF4J für Logging
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Markiert die Klasse als Spring-Service – wird automatisch als Bean erkannt
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Value;

// Service-Klasse zum Veröffentlichen von MQTT-Nachrichten
@Service
public class MqttPublisher {

    // Logger für diese Klasse
    private static final Logger logger = LoggerFactory.getLogger(MqttPublisher.class);

    // Adresse des MQTT-Brokers (hier über das Internet erreichbar)
    @Value("${mqtt.broker.url}")
    private String broker;

    // Basis-Client-ID (wird bei jedem Aufruf dynamisch erweitert)
    private static final String CLIENT_ID = "mqttRestPublisher";

    // Authentifizierungsdaten für den Broker
    @Value("${mqtt.broker.username}")
    private String username;
    @Value("${mqtt.broker.password}")
    private String password;

    // Veröffentlicht einen Steuerbefehl (Modus) über MQTT an ein festes Topic
    public void publishControlCommand(int mode) throws MqttException {
        // Logge die Absicht, eine MQTT-Nachricht zu senden
        logger.info("MQTT-Nachricht wird vorbereitet: Mode={} → Topic=Wago750/Control", mode);

        // Erzeugt einen neuen MQTT-Client mit dynamischer ID
        MqttClient client = new MqttClient(broker, CLIENT_ID + "_" + System.currentTimeMillis());

        // Konfiguriert Verbindungsoptionen (Benutzer, Passwort, Clean Session)
        MqttConnectOptions options = new MqttConnectOptions();
        options.setUserName(username);
        options.setPassword(password.toCharArray());
        options.setCleanSession(true);

        // Verbindung zum MQTT-Broker aufbauen
        client.connect(options);
        logger.debug("Mit MQTT-Broker verbunden: {}", BROKER);

        // Definiert das Ziel-Topic und den Payload (Modus als String)
        String topic = "Wago750/Control";
        String payload = String.valueOf(mode);

        // Erstellt die MQTT-Nachricht mit dem Payload
        MqttMessage message = new MqttMessage(payload.getBytes());
        message.setQos(0);

        // Nachricht veröffentlichen
        client.publish(topic, message);
        logger.info("MQTT-Nachricht gesendet → Topic: {}, Payload: {}", topic, payload);

        // Trennen der Verbindung und Ressourcen freigeben
        client.disconnect();
        client.close();
        logger.debug("Verbindung zum MQTT-Broker geschlossen.");
    }
}
*/

package de.hochschulebochum.mqttrestservice.service;

// MQTT-Client-Importe (Paho)
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

// Logging mit SLF4J
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Spring-Annotation für Service-Komponente
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

// Micrometer für Prometheus-Metriken
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

/**
 * Service-Klasse für das Versenden von MQTT-Steuerbefehlen.
 * Zusätzlich werden über Micrometer Prometheus-kompatible Metriken bereitgestellt.
 */
@Service
public class MqttPublisher {

    // Logger für Debug- und Info-Ausgaben
    private static final Logger logger = LoggerFactory.getLogger(MqttPublisher.class);

    // Basis-Client-ID für MQTT-Verbindung (wird dynamisch erweitert)
    private static final String CLIENT_ID = "mqttRestPublisher";

    private final String broker;
    private final String username;
    private final String password;

    // Micrometer-Zähler für gesendete Befehle
    private final Counter commandSentCounter;

    // Micrometer-Zähler für fehlgeschlagene Verbindungen/Sendeversuche
    private final Counter commandFailureCounter;


    /**
     * Konstruktor – Initialisiert Prometheus-kompatible Counter.
     */
    public MqttPublisher(
            MeterRegistry registry,
            @Value("${mqtt.broker.url}") String broker,
            @Value("${mqtt.broker.username}") String username,
            @Value("${mqtt.broker.password}") String password) {
        this.broker = broker;
        this.username = username;
        this.password = password;
        this.commandSentCounter = registry.counter("mqtt_commands_sent_total");
        this.commandFailureCounter = registry.counter("mqtt_command_failures_total");
    }

    /**
     * Veröffentlicht einen Steuerbefehl (0–3) über MQTT an ein festes Topic.
     * Dabei werden Metriken zu Erfolgen/Fehlern aktualisiert.
     * @param mode Steuerbefehl (z. B. 0 = aus, 1 = an, etc.)
     * @throws MqttException Wenn beim Verbindungsaufbau oder Senden ein Fehler auftritt
     */
    public void publishControlCommand(int mode) throws MqttException {
        logger.info("MQTT-Nachricht wird vorbereitet: Mode={} → Topic=Wago750/Control", mode);

        // Dynamische Client-ID pro Verbindung
        MqttClient client = new MqttClient(broker, CLIENT_ID + "_" + System.currentTimeMillis());

        // MQTT-Verbindungsoptionen setzen
        MqttConnectOptions options = new MqttConnectOptions();
        options.setUserName(username);
        options.setPassword(password.toCharArray());
        options.setCleanSession(true);

        try {
            // Verbindung zum MQTT-Broker aufbauen
            client.connect(options);
            logger.debug("Mit MQTT-Broker verbunden: {}", broker);

            // Ziel-Topic und Payload definieren
            String topic = "Wago750/Control";
            String payload = String.valueOf(mode);

            // Nachricht mit Payload erzeugen (QoS 0 = "fire and forget")
            MqttMessage message = new MqttMessage(payload.getBytes());
            message.setQos(0);

            // Nachricht senden
            client.publish(topic, message);
            logger.info("MQTT-Nachricht gesendet → Topic: {}, Payload: {}", topic, payload);

            // Erfolgszähler inkrementieren
            commandSentCounter.increment();

        } catch (MqttException e) {
            // Fehlerzähler inkrementieren und weiterreichen
            logger.error("Fehler beim Senden der MQTT-Nachricht: {}", e.getMessage());
            commandFailureCounter.increment();
            throw e;

        } finally {
            // Verbindung sauber trennen
            if (client.isConnected()) {
                client.disconnect();
                logger.debug("Verbindung zum MQTT-Broker geschlossen.");
            }
            client.close(); // Ressourcen freigeben
        }
    }
}
