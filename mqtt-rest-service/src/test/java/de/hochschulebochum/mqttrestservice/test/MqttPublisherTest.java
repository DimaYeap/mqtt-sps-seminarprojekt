/*

package de.hochschulebochum.mqttrestservice.test;

import de.hochschulebochum.mqttrestservice.service.MqttClientFactory;
import de.hochschulebochum.mqttrestservice.service.MqttPublisher;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.eclipse.paho.client.mqttv3.MqttClient; // ⬅️ Wichtig: Konkrete Klasse, nicht das Interface!
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

/**
 * Testklasse für den MqttPublisher.
 * Testet, ob publishControlCommand() korrekt funktioniert und eine Nachricht über den MQTT-Client sendet.

public class MqttPublisherTest {

    @Test
    void testPublishControlCommandSendsMessage() throws Exception {
        // ✅ Mock für MeterRegistry + Zähler erstellen
        MeterRegistry mockRegistry = mock(MeterRegistry.class);
        Counter mockSuccess = mock(Counter.class);
        Counter mockFailure = mock(Counter.class);

        // Simuliere Rückgabe von mockSuccess / mockFailure bei counter-Aufruf
        when(mockRegistry.counter("mqtt_commands_sent_total")).thenReturn(mockSuccess);
        when(mockRegistry.counter("mqtt_command_failures_total")).thenReturn(mockFailure);

        // ✅ MqttClient mocken – ACHTUNG: MqttClient (nicht IMqttClient)
        MqttClient mockClient = mock(MqttClient.class);
        when(mockClient.isConnected()).thenReturn(true);

        // ✅ Factory mocken: gib mockClient zurück
        MqttClientFactory mockFactory = mock(MqttClientFactory.class);
        when(mockFactory.create(anyString(), anyString())).thenReturn(mockClient);

        // ✅ Publisher erzeugen mit gemockter Registry & Factory
        MqttPublisher publisher = new MqttPublisher(mockRegistry, mockFactory);

        // ➤ Methode aufrufen
        publisher.publishControlCommand(1);

        // ✅ Sicherstellen, dass publish() korrekt aufgerufen wurde
        verify(mockClient, times(1)).publish(eq("Wago750/Control"), any(MqttMessage.class));

        // ✅ Erfolgszähler muss erhöht worden sein
        verify(mockSuccess, times(1)).increment();
    }
 }
 */