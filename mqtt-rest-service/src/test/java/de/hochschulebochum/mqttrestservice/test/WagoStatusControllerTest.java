/*
// WagoStatusControllerTest.java
package de.hochschulebochum.mqttrestservice.test;

import de.hochschulebochum.mqttrestservice.controller.WagoStatusController;
import de.hochschulebochum.mqttrestservice.model.WagoStatus;
import de.hochschulebochum.mqttrestservice.repository.WagoStatusRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

/**
 * Unit-Test für den WagoStatusController.
 * Testet, ob die Methode getLatestStatus() den aktuellsten Eintrag korrekt zurückliefert.

@ExtendWith(MockitoExtension.class)
public class WagoStatusControllerTest {

    // Erstelle ein Mock-Repository für die Datenbank
    @Mock
    private WagoStatusRepository repository;

    // Injiziere das Mock-Repository in den Controller
    @InjectMocks
    private WagoStatusController controller;

    @Test
    void testGetLatestStatusReturnsCorrectValue() {
        // Simuliere einen WagoStatus-Datensatz mit Status 123
        WagoStatus mockedStatus = new WagoStatus();
        mockedStatus.setStatus(123);

        // Repository soll den simulierten Status zurückgeben
        when(repository.findTopByOrderByTimestampDesc()).thenReturn(mockedStatus);

        // Controller-Methode aufrufen
        WagoStatus result = controller.getLatestStatus();

        // Überprüfen, ob der zurückgegebene Status korrekt ist
        assertEquals(123, result.getStatus());

        // Sicherstellen, dass das Repository korrekt aufgerufen wurde
        verify(repository, times(1)).findTopByOrderByTimestampDesc();
    }
}

*/

package de.hochschulebochum.mqttrestservice.test;

import de.hochschulebochum.mqttrestservice.controller.WagoStatusController;
import de.hochschulebochum.mqttrestservice.model.WagoStatus;
import de.hochschulebochum.mqttrestservice.repository.WagoStatusRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

/**
 * Testklasse für den WagoStatusController.
 * Prüft, ob die Methode getLatestStatus() den korrekten WagoStatus zurückgibt.
 */
@ExtendWith(MockitoExtension.class)
public class WagoStatusControllerTest {

    @Mock
    private WagoStatusRepository wagoStatusRepository;

    @InjectMocks
    private WagoStatusController controller;

    @Test
    void testGetLatestStatusReturnsCorrectValue() {
        // Testdaten vorbereiten
        WagoStatus status = new WagoStatus();
        status.setStatus(255); // Beispiel: Alle 8 Lampen an

        // Verhalten des Repositories simulieren
        when(wagoStatusRepository.findTopByOrderByTimestampDesc()).thenReturn(status);

        // Methode aufrufen
        WagoStatus result = controller.getLatestStatus();

        // Ergebnis prüfen
        assertEquals(255, result.getStatus());
    }
}
