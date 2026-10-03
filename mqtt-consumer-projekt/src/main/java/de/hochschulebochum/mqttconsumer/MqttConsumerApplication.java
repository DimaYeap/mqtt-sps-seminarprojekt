/**
 * Die Klasse MqttConsumerApplication ist der Einstiegspunkt der gesamten Anwendung.
 * Sie verwendet die Annotation @SpringBootApplication, um alle Komponenten automatisch
 * zu konfigurieren (Component Scan, Auto Configuration etc.).
 *
 * Über SpringApplication.run(...) wird der Spring-Kontext aufgebaut und der MQTT-Listener aktiviert.
 *
 * Zusätzlich wird SLF4J für das Logging verwendet, um den Startvorgang in der Konsole oder Log-Datei
 * nachvollziehen zu können.
 *
 * Diese Klasse ist essenziell – ohne sie würde das Projekt nicht starten. Sie bildet die Brücke
 * zwischen dem Java-Programm und dem Spring-Boot-Framework.
 */

package de.hochschulebochum.mqttconsumer;

// Importiert SLF4J für Logging
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

// Importiert die Spring-Boot-Komponenten zum Starten der Anwendung
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Diese Annotation markiert die Klasse als Hauptklasse einer Spring-Boot-Anwendung
@SpringBootApplication
public class MqttConsumerApplication {

    // Initialisiert einen Logger für diese Klasse mit Hilfe von SLF4J
    private static final Logger logger = LoggerFactory.getLogger(MqttConsumerApplication.class);

    // Einstiegspunkt der Anwendung (wird beim Start ausgeführt)
    public static void main(String[] args) {

        // Setzt den App-Namen als Log-Kontext (erscheint im Log-Pattern mit [%X{app}])
        MDC.put("app", "mqtt-consumer");

        // Logt eine Info-Nachricht vor dem eigentlichen Start (wird in der Konsole oder Datei angezeigt)
        logger.info("MQTT Consumer Microservice wird gestartet...");

        // Startet den Spring Boot Kontext und alle konfigurierten Komponenten
        SpringApplication.run(MqttConsumerApplication.class, args);

        // Logt eine Info-Nachricht nach erfolgreichem Start
        logger.info("MQTT Consumer Microservice wurde erfolgreich gestartet.");
    }
}