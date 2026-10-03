package de.hochschulebochum.mqttrestservice.test;

import de.hochschulebochum.mqttrestservice.service.MqttPublisher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest // Startet Spring-Kontext inkl. Controller und Service-Schicht
@AutoConfigureMockMvc // Aktiviert HTTP-Simulation
public class WagoControlIntegrationTest {

    @Autowired
    private MockMvc mockMvc; // Test-Client für HTTP-Requests

    @MockBean
    private MqttPublisher mqttPublisher; // Ersetze echten Publisher durch einen Mock (zum Überprüfen)

    /**
     * Testfall:
     * Simuliert eine gültige POST-Anfrage an /api/wago/control/1
     * und überprüft, ob der MQTT-Publisher mit dem Wert 1 aufgerufen wurde.
     */

    @Test
void testPostTriggersMqttPublish() throws Exception {
    // Schicke eine JSON-Nachricht mit einem "mode"-Wert
    String payload = """
    {
      "mode": 1
    }
    """;

    // Sende POST-Request an /api/control
    mockMvc.perform(post("/api/wago/control/1")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(payload))
            .andExpect(status().isOk());

    // Überprüfe, ob die Methode publishControlCommand(1) aufgerufen wurde
    verify(mqttPublisher, times(1)).publishControlCommand(eq(1));
}

}
