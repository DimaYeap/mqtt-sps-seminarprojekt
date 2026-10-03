/*
 * Das SollWertRepository ist ein Interface, das alle Standardmethoden von MongoRepository
 * für das Modell SollWert erbt.
 * Zusätzlich enthält es eine Methode findTopByOrderByTimestampDesc(),
 * mit der der aktuellste Sollwert abgerufen weredn kann.
 * Die Daten stammen aus der MongoDB-Collection s7_soll und werden durch Spring automatisch verarbeitet - ganz ohne eigene Query-Definition.
 */

package de.hochschulebochum.mqttconsumer.repository;

//Importiert das zu verwaltende Datenmodell
import de.hochschulebochum.mqttconsumer.model.SollWert;
//Stellt die Verbindung zur MongoDB her, mit vielen Standardmethoden
import org.springframework.data.mongodb.repository.MongoRepository;
//Interface für den Zugriff auf SollWert-Dokumente in MongoDB
public interface SollWertRepository extends MongoRepository<SollWert, String> {
        //Benutzerdefinierte Methode: Liefert neusten Sollwert nach Zeitstempel
        SollWert findTopByOrderByTimestampDesc();
}
