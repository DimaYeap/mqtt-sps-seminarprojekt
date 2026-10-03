package de.hochschulebochum.mqttconsumer.test;

// Modellklasse für den Wago-Status (status + timestamp)
import de.hochschulebochum.mqttconsumer.model.WagoStatus;

// Repository, über das du auf die MongoDB-Collection "wago_status" zugreifst
import de.hochschulebochum.mqttconsumer.repository.WagoStatusRepository;

// Testframework JUnit Jupiter
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Startet den vollständigen Spring-Boot-Kontext für echte Integrationstests
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;

// Für Zeitstempel im Testobjekt
import java.time.Instant;

// Für das Ergebnis aus der Datenbank
import java.util.List;

// Assertion: Prüft, ob Liste NICHT leer ist
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Integrationstest zur Prüfung, ob ein WagoStatus-Objekt
 * korrekt in die MongoDB geschrieben und über das Repository wiedergefunden wird.
 */
@SpringBootTest
public class WagoStatusIntegrationTest {

    // Repository wird automatisch von Spring injiziert
    @Autowired
    private WagoStatusRepository repository;

    /**
     * Vor jedem Test wird die gesamte Datenbank geleert,
     * damit die Tests unabhängig voneinander laufen.
     */
    @BeforeEach
    void clearDb() {
        repository.deleteAll();
    }

    /**
     * Testfall:
     * - Speichere ein WagoStatus-Objekt mit einem eindeutigen Statuswert
     * - Suche diesen Wert anschließend wieder mit findByStatus(...)
     * - Der Test schlägt fehl, wenn der Wert nicht gefunden wird
     */
    @Test
    void testSaveAndFindByStatus() {
        int testValue = 999999; // Eindeutiger Testwert, der sicher nicht zufällig vorkommt

        // Neues Testobjekt erstellen
        WagoStatus status = new WagoStatus();
        status.setStatus(testValue);
        status.setTimestamp(Instant.now());

        // In die MongoDB speichern
        repository.save(status);

        // Suche gezielt nach diesem Wert
        List<WagoStatus> result = repository.findByStatus(testValue);

        // Prüfe, ob der Wert wirklich gefunden wurde
        assertFalse(result.isEmpty(), "Der gespeicherte Statuswert wurde NICHT in der Datenbank gefunden!");
    }
}





/*
package de.hochschulebochum.mqttconsumer.test;

import de.hochschulebochum.mqttconsumer.model.WagoStatus;
import de.hochschulebochum.mqttconsumer.repository.WagoStatusRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.junit.jupiter.api.Assertions.assertFalse;


import java.time.Instant;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


Test funktioniert nur wenn die MQTT Verbindung unterbrochen ist.

@SpringBootTest // Startet den gesamten Spring-Kontext inkl. REST & DB
@AutoConfigureMockMvc // Ermöglicht das Testen von REST-Endpunkten mit MockMvc
public class WagoStatusIntegrationTest {

    @Autowired
    private MockMvc mockMvc; // Simuliert HTTP-Anfragen an die REST-API

    @Autowired
    private WagoStatusRepository repository; // Zugriff auf die MongoDB-Testdatenbank

    @BeforeEach
    void clearDb() {
        // Vor jedem Test: Datenbank leeren für isolierte Tests
        repository.deleteAll();
    }

    @Test
    void testSavedMqttDataIsAccessibleViaRest() throws Exception {
        // Simuliere eine empfangene MQTT-Nachricht (direkt speichern)
        WagoStatus status = new WagoStatus();
        status.setStatus(123456); // beliebiger Testwert
        status.setTimestamp(Instant.now());
        repository.save(status);

        // REST-Aufruf an /api/wago/latest und prüfen, ob der gespeicherte Wert korrekt zurückkommt
        mockMvc.perform(get("/api/wago/latest"))
                .andExpect(status().isOk()) // HTTP 200 erwartet
                .andExpect(jsonPath("$.status").value(123456)); // JSON-Feld "status" muss 99 sein
    }
}

 * */