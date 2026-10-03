package de.hochschulebochum.mqttrestservice.model;

// Annotationen für MongoDB-Dokumente
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

// Diese Klasse wird in der MongoDB-Collection "s7_soll" gespeichert
@Document(collection = "s7_soll")
public class SollWert {

    // Primärschlüssel für das Dokument – wird automatisch von MongoDB vergeben
     @Id
    private String id;
    // Der Sollwert, also ein Zielwert, der z. B. vom System erreicht werden soll
    private double wert;

    // Zeitpunkt der Sollwert-Setzung (wird beim Erstellen automatisch gesetzt)
    private Instant timestamp = Instant.now();

    // Getter und Setter für die ID
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    // Getter und Setter für den Sollwert
    public double getWert() { return wert; }
    public void setWert(double wert) { this.wert = wert; }

    // Getter und Setter für den Zeitstempel
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
