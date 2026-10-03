/*
 * Die Klasse IstWert ist ein Datenmodell für die Ist-Temperaturwerte der S7-1500.
 * Sie wird als Dokument in der MongoDB-Collection s7_ist gespeichert.
 * Die Klasse enthält:
 * - eine eindeutige ID (@Id)
 * - das Feld wert (der eigentliche Messwert),
 * - und einen Zeitstempel, der automatisch gesetzt wird.
 *
 *   Diese Datenstruktur ermöglicht es, Messwerte eindeutig zu identifizieren und später in der Datenbank abzufragen oder über die API bereitzustellen.
 */

package de.hochschulebochum.mqttconsumer.model;

// Annotation für die ID des MongoDB-Dokuments
import org.springframework.data.annotation.Id;

// Markiert das Objekt als Dokument für MongoDB und ordnet es einer Collection zu
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

// Diese Klasse wird in der MongoDB-Collection "s7_ist" gespeichert
@Document(collection = "s7_ist")
public class IstWert {

    @Id                                          // Die ID des Dokuments in MongoDB (wird automatisch vergeben, wenn nicht gesetzt)
    private String id;
    private double wert;                         // Der empfangene Ist-Wert, z. B. Temperaturwert von der S7-1500
    private Instant timestamp = Instant.now();   // Zeitstempel: wann der Wert empfangen/erstellt wurde

    // Getter und Setter für Zugriff von außen (z. B. durch Repository, REST-API, JSON-Serialisierung)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public double getWert() { return wert; }
    public void setWert(double wert) { this.wert = wert; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
