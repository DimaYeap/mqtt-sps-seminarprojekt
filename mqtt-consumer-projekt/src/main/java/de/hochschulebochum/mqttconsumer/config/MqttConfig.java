package de.hochschulebochum.mqttconsumer.config;

// Verbindung zu MQTT-Broker (Paho)
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;

// Spring-Konfiguration & Bean-Definition
import org.springframework.context.annotation.*;

// Spring Integration für Messaging mit MQTT
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.core.MessageProducer;
import org.springframework.integration.mqtt.core.*;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.support.DefaultPahoMessageConverter;

// Spring Messaging (Channels, Handler etc.)
import org.springframework.messaging.*;

// Eigene Datenmodelle für die gespeicherten Werte
import de.hochschulebochum.mqttconsumer.model.*;

// Repositories für den Datenbankzugriff
import de.hochschulebochum.mqttconsumer.repository.*;

// Ermöglicht das automatische Einfügen von Abhängigkeiten
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

// SLF4J Logger-Import für Logging
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Configuration // Kennzeichnet diese Klasse als Spring-Konfiguration
public class MqttConfig {

    // Logger-Instanz für diese Klasse
    private static final Logger logger = LoggerFactory.getLogger(MqttConfig.class);

    // MQTT-Verbindungsdaten
    @Value("${mqtt.broker.url}")
    private String broker;
    private final String clientId = "spring-consumer-client";
    private final String topic = "#"; // '#' abonniert alle verfügbaren Topics
    @Value("${mqtt.broker.username}")
    private String username;
    @Value("${mqtt.broker.password}")
    private String password;

    // Verbindungsoptionen für den MQTT-Broker
    @Bean
    public MqttConnectOptions mqttConnectOptions() {
        MqttConnectOptions options = new MqttConnectOptions();
        options.setServerURIs(new String[]{broker});
        options.setUserName(username);
        options.setPassword(password.toCharArray());
        options.setAutomaticReconnect(true); // Automatisch neu verbinden
        options.setCleanSession(true); // Keine alten Nachrichten zwischenspeichern
        return options;
    }

    // MQTT-Client-Fabrik auf Basis der Verbindungsoptionen
    @Bean
    public MqttPahoClientFactory mqttClientFactory() {
        DefaultMqttPahoClientFactory factory = new DefaultMqttPahoClientFactory();
        factory.setConnectionOptions(mqttConnectOptions());
        return factory;
    }

    // Eingangs-Channel für eingehende MQTT-Nachrichten
    @Bean
    public MessageChannel mqttInputChannel() {
        return new DirectChannel();
    }

    // Adapter, der eingehende MQTT-Nachrichten empfängt und weiterleitet
    @Bean
    public MessageProducer inbound() {
        MqttPahoMessageDrivenChannelAdapter adapter =
                new MqttPahoMessageDrivenChannelAdapter(clientId, mqttClientFactory(), topic);
        adapter.setCompletionTimeout(5000); // Timeout
        adapter.setConverter(new DefaultPahoMessageConverter()); // MQTT → String
        adapter.setQos(1); // Quality of Service
        adapter.setOutputChannel(mqttInputChannel());
        return adapter;
    }

    // Handler für eingehende MQTT-Nachrichten
    @Bean
    @ServiceActivator(inputChannel = "mqttInputChannel") // hört auf Nachrichten und verarbeitet diese
    public MessageHandler handler() {
        return message -> {
            String topic = String.valueOf(message.getHeaders().get("mqtt_receivedTopic"));
            String payload = String.valueOf(message.getPayload());

            logger.info("📥 MQTT empfangen – Topic: {}, Payload: {}", topic, payload);

            try {
                switch (topic) {
                    case "Wago750/Status":
                        int statusValue = Integer.parseInt(payload.replace("[", "").replace("]", "").trim());
                        WagoStatus status = new WagoStatus();
                        status.setStatus(statusValue);
                        wagoRepo.save(status);
                        logger.info("✅ WAGO gespeichert: {}", statusValue);
                        break;

                    case "S7_1500/Temperatur/Ist":
                        double istWert = Double.parseDouble(payload.trim());
                        IstWert ist = new IstWert();
                        ist.setWert(istWert);
                        istRepo.save(ist);
                        logger.info("✅ Ist-Wert gespeichert: {}", istWert);
                        break;

                    case "S7_1500/Temperatur/Soll":
                        double sollWert = Double.parseDouble(payload.trim());
                        SollWert soll = new SollWert();
                        soll.setWert(sollWert);
                        sollRepo.save(soll);
                        logger.info("✅ Soll-Wert gespeichert: {}", sollWert);
                        break;

                    case "S7_1500/Temperatur/Differenz":
                        double diffWert = Double.parseDouble(payload.trim());
                        DifferenzWert diff = new DifferenzWert();
                        diff.setWert(diffWert);
                        diffRepo.save(diff);
                        logger.info("✅ Differenz-Wert gespeichert: {}", diffWert);
                        break;

                    default:
                        logger.warn("⚠️ Unbehandeltes Topic empfangen: {}", topic);
                }
            } catch (Exception e) {
                logger.error("❌ Fehler bei Verarbeitung von Topic \"{}\": {}", topic, e.getMessage());
            }
        };
    }

    // Einbindung der Repository-Beans zur Datenbank-Speicherung
    @Autowired private WagoStatusRepository wagoRepo;
    @Autowired private IstWertRepository istRepo;
    @Autowired private SollWertRepository sollRepo;
    @Autowired private DifferenzWertRepository diffRepo;
}
