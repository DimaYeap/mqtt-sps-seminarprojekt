package de.hochschulebochum.mqttrestservice.controller;

// Importiert das WagoStatus-Datenmodell und das zugehörige Repository
import de.hochschulebochum.mqttrestservice.model.WagoStatus;
import de.hochschulebochum.mqttrestservice.repository.WagoStatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

// Importiert SLF4J für Logging
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Kennzeichnet die Klasse als REST-Controller
@RestController
// Basis-URL: /api/wago
@RequestMapping("/api/wago")
public class WagoStatusController {

    // Logger-Instanz für diese Klasse
    private static final Logger logger = LoggerFactory.getLogger(WagoStatusController.class);

    // Repository für Datenbankzugriff auf WagoStatus-Einträge
    @Autowired
    private WagoStatusRepository repo;

    // GET-Endpunkt für den aktuellsten Status (z. B. zuletzt empfangen von WAGO)
    @GetMapping("/latest")
    public WagoStatus getLatestStatus() {
        logger.info("GET /api/wago/latest aufgerufen");

        WagoStatus status = repo.findTopByOrderByTimestampDesc();

        if (status != null) {
            logger.debug("Letzter Status erfolgreich abgerufen: {}", status.getStatus());
        } else {
            logger.warn("Kein WagoStatus in der Datenbank gefunden!");
        }

        return status;
    }

    // GET-Endpunkt für den aktuellsten Status, zusätzlich als Binärdarstellung
    @GetMapping("/latest/binary")
    public Map<String, Object> getLatestAsBinary() {
        logger.info("GET /api/wago/latest/binary aufgerufen");

        // Letzten Eintrag aus der Datenbank abrufen
        WagoStatus latest = repo.findTopByOrderByTimestampDesc();

        // Wenn kein Eintrag vorhanden ist, auf 0 zurückgreifen
        int status = latest != null ? latest.getStatus() : 0;

        logger.debug("Status zur Binärumwandlung: {}", status);

        // Umwandlung des Integer-Status in eine 16-Bit-Binärliste (von Bit 15 bis Bit 0)
        List<Integer> binary = new ArrayList<>();
        for (int i = 15; i >= 0; i--) {
            binary.add((status >> i) & 1);
        }

        // Ergebnis als Map zusammenbauen (JSON-kompatibel)
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", status);
        result.put("binary", binary);

        logger.debug("Binärdarstellung: {}", binary);

        return result;
    }
}
