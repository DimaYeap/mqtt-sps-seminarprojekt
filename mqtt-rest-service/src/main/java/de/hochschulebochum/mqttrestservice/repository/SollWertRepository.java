// Dieses Package enthält alle Repository-Interfaces zur Anbindung an MongoDB.
// Die Interfaces erben von MongoRepository und ermöglichen CRUD-Operationen
// sowie benutzerdefinierte Abfragen auf den Datenmodellen.
package de.hochschulebochum.mqttrestservice.repository;

// Importiert das Datenmodell für Soll-Werte
import de.hochschulebochum.mqttrestservice.model.SollWert;
// Importiert die MongoDB-Repository-Basisfunktionen
import org.springframework.data.mongodb.repository.MongoRepository;

// Repository-Interface für SollWert-Dokumente in der MongoDB
public interface SollWertRepository extends MongoRepository<SollWert, String> {
    // Liefert den neuesten SollWert anhand des Zeitstempels (absteigend sortiert)
    SollWert findTopByOrderByTimestampDesc();
}
