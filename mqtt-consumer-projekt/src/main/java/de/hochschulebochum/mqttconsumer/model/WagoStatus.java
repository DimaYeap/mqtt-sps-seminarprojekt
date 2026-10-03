/*
 * Die Klasse WagoStatus ist ein Datenmodell für den Status der Wago 750 SPS, also z. B. ob ein Licht an- oder ausgeschaltet ist.
 * Sie wird in der MongoDB-Collection wago_status gespeichert.
 * Die Klasse besteht aus:
 * - einem eindeutigen Identifier (@Id),
 * - einem int - Feld status, das 0 oder 1 sein kann,
 * - und einem automatisch gesetzten Zeitstempel.
 * Diese Werte werden durch MQTT-Nachrichten empfangen, gespeichert und über REST-Endpunkte abrufbar gemacht.
 */

package de.hochschulebochum.mqttconsumer.model;

// Annotation für MongoDB-Dokument-ID
import org.springframework.data.annotation.Id;

// Markiert diese Klasse als MongoDB-Dokument und ordnet sie einer Collection zu
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

// Die Werte werden in der MongoDB-Collection "wago_status" gespeichert
@Document(collection = "wago_status")
public class WagoStatus {

    // Dieses Feld dient als eindeutige ID (wird automatisch generiert)
    @Id
    private String id;
    // Der Statuswert der Wago 750 (z. B. 0 = AUS, 1 = EIN)
    private int status;
    // Automatisch gesetzter Zeitstempel beim Erstellen des Objekts
    private Instant timestamp = Instant.now();

    // Getter & Setter – ermöglichen Zugriff von außen und sind notwendig für Spring & JSON-Mapping
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
