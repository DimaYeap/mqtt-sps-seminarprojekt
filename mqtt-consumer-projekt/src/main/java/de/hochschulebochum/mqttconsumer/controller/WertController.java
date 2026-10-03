/*
 * In dieser Controller-Klasse stelle ich drei GET-Endpunkte bereit,
 * über die ich per HTTP die in der Datenbank gespeicherten Ist-, Soll- und Differenzwerte als JSON abrufen kann.
 * Die Daten wurden vorher über MQTT empfangen und persistiert (dauerhaft speichern).
 * Die Klasse nutzt Constructor Injection zur Übergabe der Repository-Objekte, was gute Praxis in Spring ist.
 */

package de.hochschulebochum.mqttconsumer.controller;

// Importiert die Datenmodelle (werden später als JSON ausgeliefert)
import de.hochschulebochum.mqttconsumer.model.IstWert;
import de.hochschulebochum.mqttconsumer.model.SollWert;
import de.hochschulebochum.mqttconsumer.model.DifferenzWert;

// Importiert die Datenbank-Repositories für den Zugriff auf gespeicherte Werte
import de.hochschulebochum.mqttconsumer.repository.IstWertRepository;
import de.hochschulebochum.mqttconsumer.repository.SollWertRepository;
import de.hochschulebochum.mqttconsumer.repository.DifferenzWertRepository;

// Importiert die nötigen Spring-Web-Annotationen
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController                                 // Markiert die Klasse als REST-Controller, der JSON zurückliefert
@RequestMapping("/api/werte")                   // Alle Endpunkte dieser Klasse beginnen mit /api/werte
public class WertController {

    // Repositories für den Datenbankzugriff
    private final IstWertRepository istWertRepository;
    private final SollWertRepository sollWertRepository;
    private final DifferenzWertRepository differenzWertRepository;

    // Konstruktor zur Übergabe der Repository-Objekte (Constructor Injection – Best Practice)
    public WertController(IstWertRepository istWertRepository, SollWertRepository sollWertRepository, DifferenzWertRepository differenzWertRepository) {
        this.istWertRepository = istWertRepository;
        this.sollWertRepository = sollWertRepository;
        this.differenzWertRepository = differenzWertRepository;
    }

    // Gibt alle gespeicherten Ist-Werte als Liste zurück
    // GET /api/werte/ist
    @GetMapping("/ist")
    public List<IstWert> getIstWerte() {
        return istWertRepository.findAll();
    }

    // Gibt alle gespeicherten Soll-Werte als Liste zurück
    // GET /api/werte/soll
    @GetMapping("/soll")
    public List<SollWert> getSollWerte() {
        return sollWertRepository.findAll();
    }

    // Gibt alle gespeicherten Differenz-Werte als Liste zurück
    // GET /api/werte/differenz
    @GetMapping("/differenz")
    public List<DifferenzWert> getDifferenzWerte() {
        return differenzWertRepository.findAll();
    }
}
