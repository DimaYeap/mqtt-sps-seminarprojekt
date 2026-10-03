// Package-Deklaration
package de.hochschulebochum.mqttrestservice.controller;

// Import des MQTT-Publishers aus dem Service-Paket
import de.hochschulebochum.mqttrestservice.service.MqttPublisher;

// MQTT-spezifische Exception
import org.eclipse.paho.client.mqttv3.MqttException;

// Spring-typische Imports für REST-Handling
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// SLF4J Logger
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Markiert die Klasse als REST-Controller (Spring übernimmt Request Handling automatisch)
@RestController
// Basis-URL für diesen Controller: /api/wago
@RequestMapping("/api/wago")
public class WagoControlController {

    // Logger-Instanz für diese Klasse
    private static final Logger logger = LoggerFactory.getLogger(WagoControlController.class);

    // Der MQTT-Publisher wird automatisch von Spring injiziert
    @Autowired
    private MqttPublisher mqttPublisher;

    // POST-Endpunkt zum Senden eines Steuerbefehls an das MQTT-Backend
    @PostMapping("/control/{mode}")
    public ResponseEntity<String> sendControlCommand(@PathVariable int mode) {
        logger.info("POST /api/wago/control/{} aufgerufen", mode);

        // Eingabewert prüfen: Nur Werte zwischen 0 und 3 sind gültig
        if (mode < 0 || mode > 3) {
            logger.warn("Ungültiger Moduswert empfangen: {}", mode);
            return ResponseEntity.badRequest().body("Nur Werte zwischen 0 und 3 erlaubt.");
        }

        try {
            // Den Steuerbefehl über MQTT senden
            mqttPublisher.publishControlCommand(mode);
            logger.info("MQTT-Steuerbefehl gesendet: Mode={}", mode);

            // Erfolgsmeldung zurückgeben
            return ResponseEntity.ok("Befehl " + mode + " gesendet.");
        } catch (MqttException e) {
            logger.error("Fehler beim Senden des MQTT-Kommandos: {}", e.getMessage());
            // Wenn beim Senden ein Fehler auftritt, gib HTTP 500 zurück
            return ResponseEntity.status(500).body("Fehler beim Senden: " + e.getMessage());
        }
    }
}
