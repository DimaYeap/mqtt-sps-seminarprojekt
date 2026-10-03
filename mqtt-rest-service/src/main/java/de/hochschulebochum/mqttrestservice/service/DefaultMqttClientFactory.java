package de.hochschulebochum.mqttrestservice.service;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.springframework.stereotype.Component;

/**
 * Standard-Implementierung des MQTT-Client-Factories.
 * Wird im Produktivbetrieb verwendet.
 */
@Component
public class DefaultMqttClientFactory implements MqttClientFactory {

    @Override
    public MqttClient create(String broker, String clientId) throws MqttException {
        return new MqttClient(broker, clientId);
    }
}
