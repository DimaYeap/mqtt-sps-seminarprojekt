/*
 * Das IstWertRepository ist ein Interface, das von MongoRepository erbt und dadurch alle
 * Standardmethoden für das Modell IstWert bereitstellt – z. B. findAll(), save() oder findById().
 * Zusätzlich habe ich eine benutzerdefinierte Methode findTopByOrderByTimestampDesc() definiert, um
 * den aktuellsten Ist-Wert abzufragen.
 * Spring erkennt automatisch anhand des Methodennamens, welche MongoDB-Query ausgeführt werden
 * soll – ganz ohne manuellen Query-Code.
 */

package de.hochschulebochum.mqttconsumer.repository;

//Importiert das zugehörige Datenmodell
import de.hochschulebochum.mqttconsumer.model.IstWert;
//Basis-Repository für MongoDB mit generischen Typen
import org.springframework.data.mongodb.repository.MongoRepository;
//Repository-Interface zur Verwaltung der IstWert-Dokumente in MongoDB
public interface IstWertRepository extends MongoRepository<IstWert, String> {
        //Eigene Abfrage: Liefert den neusten
        IstWert findTopByOrderByTimestampDesc();
}
