
// S7ControllerTest.java
package de.hochschulebochum.mqttrestservice.test;

import de.hochschulebochum.mqttrestservice.controller.S7Controller;
import de.hochschulebochum.mqttrestservice.model.IstWert;
import de.hochschulebochum.mqttrestservice.repository.IstWertRepository;
//import de.hochschulebochum.mqttrestservice.repository.SollWertRepository;
//import de.hochschulebochum.mqttrestservice.repository.DifferenzWertRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;



 // Aktiviert die Unterstützung für Mockito in JUnit 5 (z. B. @Mock & @InjectMocks)
@ExtendWith(MockitoExtension.class)
public class S7ControllerTest {

    // Erstellt ein Mock-Objekt für das Repository, das normalerweise die Datenbank abfragt
    @Mock
    private IstWertRepository istWertRepository;

    // Erstellt eine Instanz des Controllers und injiziert automatisch das Mock-Repository
    @InjectMocks
    private S7Controller controller;

    // Testet die Methode letzterIst() im S7Controller
    @Test
    void testLetzterIstWert() {
        // Simuliere einen Rückgabewert aus der Datenbank (hier: 42.0)
        IstWert wert = new IstWert();
        wert.setWert(42.0);

        // Konfiguriere das Mock: Wenn die Repository-Methode aufgerufen wird, gib das simulierte Objekt zurück
        when(istWertRepository.findTopByOrderByTimestampDesc()).thenReturn(wert);

        // Rufe die Methode auf, die getestet werden soll
        IstWert result = controller.letzterIst();

        // Überprüfe, ob der erwartete Wert korrekt zurückgegeben wird
        assertEquals(42.0, result.getWert());
    }

    @Test
    void testLetzterIstWertReturnsNull() {
        // Simuliere: Es gibt keinen Eintrag in der Datenbank
        when(istWertRepository.findTopByOrderByTimestampDesc()).thenReturn(null);

    // Methode aufrufen
        IstWert result = controller.letzterIst();

    // Überprüfen, ob null korrekt zurückgegeben wird
        assertNull(result);
}

}
