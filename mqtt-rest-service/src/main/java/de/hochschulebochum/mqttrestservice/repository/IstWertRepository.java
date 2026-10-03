// Dieses Package enthält alle Repository-Interfaces zur Anbindung an MongoDB.
// Die Interfaces erben von MongoRepository und ermöglichen CRUD-Operationen
// sowie benutzerdefinierte Abfragen auf den Datenmodellen.
package de.hochschulebochum.mqttrestservice.repository;

// Importiert das Datenmodell für Ist-Werte
import de.hochschulebochum.mqttrestservice.model.IstWert;
// Importiert die Spring-Data-Basis-Schnittstelle für MongoDB
import org.springframework.data.mongodb.repository.MongoRepository;
// Repository-Interface für IstWert-Dokumente
public interface IstWertRepository extends MongoRepository<IstWert, String> {
    // Gibt den neuesten IstWert basierend auf dem Timestamp zurück
    IstWert findTopByOrderByTimestampDesc();
}
