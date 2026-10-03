package de.hochschulebochum.mqttconsumer.test;

import de.hochschulebochum.mqttconsumer.controller.WertController;
import de.hochschulebochum.mqttconsumer.model.IstWert;
import de.hochschulebochum.mqttconsumer.model.SollWert;
import de.hochschulebochum.mqttconsumer.model.DifferenzWert;
import de.hochschulebochum.mqttconsumer.repository.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mock;
import org.mockito.InjectMocks;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * Testklasse für den WertController, der die Endpunkte /ist, /soll und /differenz bereitstellt.
 */
@ExtendWith(MockitoExtension.class)
public class WertControllerTest {

    // Simulierte Repositories
    @Mock private IstWertRepository istRepo;
    @Mock private SollWertRepository sollRepo;
    @Mock private DifferenzWertRepository diffRepo;

    // Der Controller bekommt die gemockten Repos injiziert
    @InjectMocks
    private WertController controller;

    // Testfall: Zwei Ist-Werte aus der Datenbank abrufen
    @Test
    void testGetIstWerte() {
        when(istRepo.findAll()).thenReturn(List.of(new IstWert(), new IstWert()));

        List<IstWert> result = controller.getIstWerte();

        assertEquals(2, result.size()); // Erwartet werden 2 Werte
    }

    // Testfall: Ein einziger Soll-Wert
    @Test
    void testGetSollWerte() {
        when(sollRepo.findAll()).thenReturn(List.of(new SollWert()));

        List<SollWert> result = controller.getSollWerte();

        assertEquals(1, result.size()); // Erwartet: 1 Eintrag
    }

    // Testfall: Leere Liste bei Differenz-Werten
    @Test
    void testGetDifferenzWerte() {
        when(diffRepo.findAll()).thenReturn(List.of());

        List<DifferenzWert> result = controller.getDifferenzWerte();

        assertTrue(result.isEmpty()); // Erwartet: leere Liste
    }
}
