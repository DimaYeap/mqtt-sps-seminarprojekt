/*
 * Das DifferenzWertRepository ist ein Interface, das von MongoRepository erbt.
 * Es stellt dadurch alle Standardmethoden zum Lesen und Schreiben in die MongoDB-Collection s7_differenz bereit
 * - z.B. findAll(), save() oder deleteById().
 * Zusätzlich habe ich eine eigene Methode findTopByOrderByTimestampDesc() definiert, um den
 * aktuellen Datensatz nach Zeitstempel zu holen - das funktioniert automatisch durch Spring Data
 * MongoDB, ohne dass ich selbst Query schreiben muss.
 *
 * repository-Package – das ist zwar klein, aber sehr wichtig, weil es die Verbindung zwischen deinem Code und der Datenbank herstellt.
 */

package de.hochschulebochum.mqttconsumer.repository;

// Importiert das Datenmodell für Differenzwerte
import de.hochschulebochum.mqttconsumer.model.DifferenzWert;
// MongoRepository stellt viele Standardmethoden bereit: save, findAll, deleteById etc.
import org.springframework.data.mongodb.repository.MongoRepository;

// Repository-Interface zur Verwaltung von DifferenzWert-Dokumenten in MongoDB
public interface DifferenzWertRepository extends MongoRepository<DifferenzWert, String> {
        // Eigene Methode: Holt den neuesten Eintrag anhand des Zeitstempels
        DifferenzWert findTopByOrderByTimestampDesc();
}
