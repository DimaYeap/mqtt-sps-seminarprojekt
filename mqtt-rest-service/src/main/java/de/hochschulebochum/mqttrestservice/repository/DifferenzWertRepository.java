// Dieses Package enthält alle Repository-Interfaces zur Anbindung an MongoDB.
// Die Interfaces erben von MongoRepository und ermöglichen CRUD-Operationen
// sowie benutzerdefinierte Abfragen auf den Datenmodellen.
package de.hochschulebochum.mqttrestservice.repository;

// Importiert das zugehörige Datenmodell
import de.hochschulebochum.mqttrestservice.model.DifferenzWert;

// MongoRepository stellt Standardmethoden bereit (findAll, save, deleteById, etc.)
import org.springframework.data.mongodb.repository.MongoRepository;

// Repository-Interface für DifferenzWert-Dokumente in MongoDB
public interface DifferenzWertRepository extends MongoRepository<DifferenzWert, String> {

    // Eigene Query-Methode: Liefert den neuesten Eintrag basierend auf Timestamp
    DifferenzWert findTopByOrderByTimestampDesc();
}
