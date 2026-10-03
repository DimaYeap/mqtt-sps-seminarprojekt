package de.hochschulebochum.mqttrestservice.service;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;

/**
 * Wrapper-Fabrik für das Erzeugen von MQTT-Clients.
 * Dient als Mock-Einstiegspunkt im Unit-Test.
 */
public interface MqttClientFactory {
    MqttClient create(String broker, String clientId) throws MqttException;
}
