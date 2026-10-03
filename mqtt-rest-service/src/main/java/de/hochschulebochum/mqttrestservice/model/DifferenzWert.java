package de.hochschulebochum.mqttrestservice.model;

//Annotationen und Datentypen für MongoDB-Dokumente
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

//Markiert die Klasse als MongoDB-Dokument in der Collection "s7_differenz"
@Document(collection = "s7_differenz")
public class DifferenzWert {

    //Eindeutige ID des Dokuments (von MongoDB automatisch verwaltet)
    @Id
    private String id;
    //Der numerische Wert der Differenz
    private double wert;
    //Zeitstempel, wann der Wert gespeichert wurde (Standard: aktueller Zeitpunkt)
    private Instant timestamp = Instant.now();

    //Getter und Setter für das ID-Feld
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    //Getter und Setter für den Differenzwert
    public double getWert() { return wert; }
    public void setWert(double wert) { this.wert = wert; }

    //Getter und Setter für den Zeitstempel
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
