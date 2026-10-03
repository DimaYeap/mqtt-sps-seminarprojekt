/*
 * Die Klasse SollWert ist ein Datenmodell für die Soll-Temperaturwerte, die von der Steuerung S7-1500 geliefert werden.
 * Diese Werte werden als Dokumente in der MongoDB-Collection s7_soll gespeichert.
 * Die Klasse enthält:
 * - ein Feld id zur eindeutigen Identifikation (@Id),
 * - das numerische Feld wert für den Sollwert,
 * - sowie einen automatisch gesetzten Zeitstempel (timestamp).
 * Sie wird im Projekt verwendet, um die Sollwerte aus MQTT-Nachrichten dauerhaft zu speichern und über die REST-API bereitzustellen.
 */

package de.hochschulebochum.mqttconsumer.model;

// Markiert die ID eines MongoDB-Dokuments
import org.springframework.data.annotation.Id;
// Verbindet diese Klasse mit einer Collection in MongoDB
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "s7_soll") // Die Daten werden in der MongoDB-Collection "s7_soll" gespeichert
public class SollWert {

    @Id // Primärschlüssel für das Dokument (automatisch vergeben, wenn nicht gesetzt)
    private String id;
    private double wert; // Der Sollwert – z. B. die gewünschte Temperatur aus der S7-1500
    private Instant timestamp = Instant.now(); // Zeitpunkt, an dem der Wert erstellt wurde

    // Getter und Setter – ermöglichen Zugriff auf die privaten Felder
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public double getWert() { return wert; }
    public void setWert(double wert) { this.wert = wert; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
