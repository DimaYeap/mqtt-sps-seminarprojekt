/*
 * Die Klasse DifferenzWert ist ein Datenmodell, das den zuletzt empfangenen Differenzwert zwischen Ist- und Solltemperatur beschreibt.
 * Sie wird als Dokument in MongoDB gespeichert, konkret in der Collection s7_differenz.
 * Die Klasse enthält:
 * - eine eindeutige ID (@Id),
 * - den Messwert (wert) und
 * - einen automatischen Zeitstempel (timestamp), der beim Erstellen gesetzt wird.
 * Diese Datenstruktur wird über ein Repository mit der Datenbank verbunden und von anderen
 * Komponenten (z. B. MQTT-Handler, REST-Controller) genutzt.
 *
 */

package de.hochschulebochum.mqttconsumer.model;

// Markiert die ID des Dokuments
import org.springframework.data.annotation.Id;

// Weist das Objekt einer Collection in MongoDB zu
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "s7_differenz") // Diese Klasse wird als Dokument in der MongoDB-Collection "s7_differenz" gespeichert
public class DifferenzWert {

    @Id // Die ID wird automatisch generiert oder bei Bedarf gesetzt
    private String id;
    private double wert; // Hier wird der empfangene Differenzwert gespeichert
    private Instant timestamp = Instant.now(); // Zeitstempel der Erstellung (wird automatisch gesetzt beim Anlegen)

    // Getter- und Setter-Methoden für Spring und Datenbankzugriff
    /*
     * Methoden, mit denen man auf private Felder einer Klasse von außen zugreifen oder sie ändern kann
     */
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public double getWert() { return wert; }
    public void setWert(double wert) { this.wert = wert; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
