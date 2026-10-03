// Dieses Package enthält alle REST-Controller des Projekts.
// Die Controller definieren die HTTP-Endpunkte (z. B. /api/wago, /api/s7),
// greifen auf Services und Repositories zu und bilden die Schnittstelle zwischen
// der Außenwelt (Frontend, Clients) und der Backend-Logik.
package de.hochschulebochum.mqttrestservice.repository;

// Importiert das WagoStatus-Datenmodell
import de.hochschulebochum.mqttrestservice.model.WagoStatus;

// Importiert die MongoRepository-Schnittstelle für generische CRUD-Funktionalität
import org.springframework.data.mongodb.repository.MongoRepository;

// Repository-Interface für WagoStatus-Dokumente in MongoDB
public interface WagoStatusRepository extends MongoRepository<WagoStatus, String> {

    // Gibt den neuesten WagoStatus-Eintrag zurück, basierend auf dem Zeitstempel
    WagoStatus findTopByOrderByTimestampDesc();
}
