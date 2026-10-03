package de.hochschulebochum.mqttrestservice;

// Importiert die Klassen zum Starten einer Spring-Boot-Anwendung
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Importiert SLF4J für Logging
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;


// Diese Annotation markiert die Klasse als Hauptkonfiguration für Spring Boot.
// Sie aktiviert u. a. Component-Scan, Auto-Konfiguration und Spring-Kontext.
@SpringBootApplication
public class MqttRestServiceApplication {

    // Erstellt eine Logger-Instanz für diese Klasse
    private static final Logger logger = LoggerFactory.getLogger(MqttRestServiceApplication.class);

    // Einstiegspunkt der Anwendung (wird beim Start ausgeführt)
    public static void main(String[] args) {

        // Setzt den App-Namen für die Logdatei
        MDC.put("app", "mqtt-rest-service");

        // Gibt eine Info-Lognachricht aus, bevor der Service startet
        logger.info("MQTT RESTful Web Service wird gestartet...");

        // Startet die Spring Boot Anwendung und initialisiert den gesamten Kontext
        SpringApplication.run(MqttRestServiceApplication.class, args);

        // Gibt eine Info-Lognachricht aus, wenn der Start abgeschlossen ist
        logger.info("MQTT RESTful Web Service wurde erfolgreich gestartet.");
    }
}
