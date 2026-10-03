package de.hochschulebochum.mqttrestservice.model;

// Annotationen für MongoDB-Dokumente
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

// Dieses Objekt wird in der Collection "wago_status" gespeichert
@Document(collection = "wago_status")
public class WagoStatus {

    // Primärschlüssel für das Dokument (wird von MongoDB vergeben)
    @Id
    private String id;

    // Der aktuelle Statuswert als Ganzzahl (z. B. Bitmaske der Wago-Ausgänge)
    private int status;
    private Instant timestamp = Instant.now();

    // Getter und Setter für die ID
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    // Getter und Setter für den Statuswert
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    // Getter und Setter für den Zeitstempel
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
