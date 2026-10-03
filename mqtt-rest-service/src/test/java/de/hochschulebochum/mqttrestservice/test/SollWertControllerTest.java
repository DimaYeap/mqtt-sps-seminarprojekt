

// SollWertControllerTest.java
package de.hochschulebochum.mqttrestservice.test;

import de.hochschulebochum.mqttrestservice.controller.S7Controller;
import de.hochschulebochum.mqttrestservice.model.SollWert;
import de.hochschulebochum.mqttrestservice.repository.IstWertRepository;
import de.hochschulebochum.mqttrestservice.repository.SollWertRepository;
import de.hochschulebochum.mqttrestservice.repository.DifferenzWertRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * Testklasse für den S7Controller.
 * Testet die Methode letzterSoll(), die den zuletzt gespeicherten SollWert zurückgibt.
 */
@ExtendWith(MockitoExtension.class)
public class SollWertControllerTest {

    // 🔧 Mocks für die drei Datenbank-Repositories
    @Mock
    private IstWertRepository istWertRepository;

    @Mock
    private SollWertRepository sollWertRepository;

    @Mock
    private DifferenzWertRepository differenzWertRepository;

    // 🧪 Controller mit den oben gemockten Repositories
    @InjectMocks
    private S7Controller controller;

    /**
     * Testfall: Wenn ein SollWert vorhanden ist, soll er korrekt zurückgegeben werden.
     */
    @Test
    void testLetzterSollReturnsCorrectValue() {
        // Simuliere ein SollWert-Objekt mit Wert 77.7
        SollWert soll = new SollWert();
        soll.setWert(77.7); // ➤ Der Setter muss im SollWert-Modell existieren

        // Verhalten des Repositories simulieren
        when(sollWertRepository.findTopByOrderByTimestampDesc()).thenReturn(soll);

        // Aufruf der Methode im Controller
        SollWert result = controller.letzterSoll();

        // Überprüfung: Wert stimmt mit simuliertem überein
        assertNotNull(result);
        assertEquals(77.7, result.getWert());
    }

    /**
     * Testfall: Wenn kein SollWert in der DB vorhanden ist, soll null zurückgegeben werden.
      */
    @Test
    void testLetzterSollReturnsNull() {
        // Simuliere leere Datenbank
        when(sollWertRepository.findTopByOrderByTimestampDesc()).thenReturn(null);

        // Methode aufrufen
        SollWert result = controller.letzterSoll();

        // Erwartung: null
        assertNull(result);
    }
}
