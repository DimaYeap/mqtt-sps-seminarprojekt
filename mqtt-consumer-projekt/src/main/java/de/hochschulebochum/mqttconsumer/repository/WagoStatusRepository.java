package de.hochschulebochum.mqttconsumer.repository;

// Importiert das Modell für Wago-Statuswerte
import de.hochschulebochum.mqttconsumer.model.WagoStatus;
// Importiert das Repository-Framework für MongoDB
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

// Repository-Interface für den Zugriff auf die MongoDB-Collection "wago_status"
public interface WagoStatusRepository extends MongoRepository<WagoStatus, String> {

     // Eigene Query-Methode: Suche alle Einträge mit einem bestimmten Status-Wert
    List<WagoStatus> findByStatus(int status);
}


/*
 * Das WagoStatusRepository ist ein Interface, das alle Standardfunktionen für das Datenmodell
 * WagoStatus bereitstellt. Er erbt von MongoRepository und ermöglicht damit z.B. das Speichern,
 * Abrufen aller Einträge und Löschen ohne eigenes SQL oder Queries.
 * Aktuell enthält es keine eigene Query-Methode, weil der aktuelle Status im Controller über die
 * zuletzt gespeicherte Liste (findAll().get(size - 1)) ermittelt wird.
 */
