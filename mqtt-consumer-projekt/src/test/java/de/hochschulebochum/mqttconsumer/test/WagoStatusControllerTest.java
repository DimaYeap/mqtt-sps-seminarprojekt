package de.hochschulebochum.mqttconsumer.test;

import de.hochschulebochum.mqttconsumer.controller.WagoStatusController;
import de.hochschulebochum.mqttconsumer.model.WagoStatus;
import de.hochschulebochum.mqttconsumer.repository.WagoStatusRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * Diese Testklasse prüft die Logik der WagoStatusController-Methoden,
 * indem das Repository gemockt wird.
 */
@ExtendWith(MockitoExtension.class)
public class WagoStatusControllerTest {

    @Mock
    private WagoStatusRepository wagoRepo; // Simuliertes Repository

    @InjectMocks
    private WagoStatusController controller; // Der Controller wird mit dem simulierten Repo getestet

    // Testfall: Wenn eine Liste mit zwei Einträgen zurückgegeben wird, soll der letzte zurückgegeben werden
    @Test
    void testGetLatest_whenListNotEmpty_returnsLast() {
        List<WagoStatus> mockList = new ArrayList<>();
        mockList.add(new WagoStatus()); // erster Eintrag
        WagoStatus last = new WagoStatus(); last.setStatus(7);
        mockList.add(last); // letzter Eintrag

        when(wagoRepo.findAll()).thenReturn(mockList);

        WagoStatus result = controller.getLatest();

        assertNotNull(result);              // Es wird etwas zurückgegeben
        assertEquals(7, result.getStatus()); // Und zwar der letzte Status
    }

    // Testfall: Wenn die Liste leer ist, soll null zurückgegeben werden
    @Test
    void testGetLatest_whenListEmpty_returnsNull() {
        when(wagoRepo.findAll()).thenReturn(new ArrayList<>()); // leere Liste

        WagoStatus result = controller.getLatest();

        assertNull(result); // Erwartung: null
    }

    // Testfall: Alle vorhandenen Einträge sollen zurückgegeben werden
    @Test
    void testGetAll_returnsAllValues() {
        List<WagoStatus> mockList = List.of(new WagoStatus(), new WagoStatus());

        when(wagoRepo.findAll()).thenReturn(mockList);

        List<WagoStatus> result = controller.getAll();

        assertEquals(2, result.size()); // Es werden zwei Einträge erwartet
    }
}
