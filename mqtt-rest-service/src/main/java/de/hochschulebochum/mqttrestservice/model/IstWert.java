package de.hochschulebochum.mqttrestservice.model;

//Annotationen für MongoDB-Dokumente
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

//Diese Klasse wird als MongoDB-Dokument in der Collection "s7_ist" gespeichert
@Document(collection = "s7_ist")
public class IstWert {

    //Primärschlüssel für das Dokument - wird von MongoDB generiert
    @Id
    private String id;

    //Der gemessene Ist-Wert (z. B. von einer Steuerung oder Sensorik)
    private double wert;

    //Der Zeitstempel, wann der Wert gespeichert wurde (Standard: Jetzt)
    private Instant timestamp = Instant.now();

    //Getter und Setter für das ID-Feld
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    //Getter und Setter für den gemessenen Ist-Wert
    public double getWert() { return wert; }
    public void setWert(double wert) { this.wert = wert; }

    //Getter und Setter für den Zeitstempel
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
