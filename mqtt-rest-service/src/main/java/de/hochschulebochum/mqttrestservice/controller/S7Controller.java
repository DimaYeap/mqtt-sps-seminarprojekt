// Package-Deklaration – ordnet die Klasse in ein Projektmodul ein
package de.hochschulebochum.mqttrestservice.controller;

// Import der benötigten Model-Klassen (Datenobjekte)
import de.hochschulebochum.mqttrestservice.model.IstWert;
import de.hochschulebochum.mqttrestservice.model.SollWert;
import de.hochschulebochum.mqttrestservice.model.DifferenzWert;

// Import der zugehörigen Repository-Schnittstellen (Datenzugriff)
import de.hochschulebochum.mqttrestservice.repository.IstWertRepository;
import de.hochschulebochum.mqttrestservice.repository.SollWertRepository;
import de.hochschulebochum.mqttrestservice.repository.DifferenzWertRepository;

// Spring Web-Annotationen für REST-Controller und HTTP-Routing
import org.springframework.web.bind.annotation.*;

import java.util.List;

// SLF4J für Logging
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// REST-Controller (Spring erstellt daraus automatisch eine HTTP-Schnittstelle)
@RestController
// Basis-URL für alle Methoden dieser Klasse
@RequestMapping("/api/s7")
public class S7Controller {

    // Logger-Instanz für diese Klasse
    private static final Logger logger = LoggerFactory.getLogger(S7Controller.class);

    // Repositories für Datenbankzugriff (Dependency Injection via Konstruktor)
    private final IstWertRepository istRepo;
    private final SollWertRepository sollRepo;
    private final DifferenzWertRepository diffRepo;

    // Konstruktor zur Initialisierung der Repository-Felder
    public S7Controller(IstWertRepository istRepo, SollWertRepository sollRepo, DifferenzWertRepository diffRepo) {
        this.istRepo = istRepo;
        this.sollRepo = sollRepo;
        this.diffRepo = diffRepo;
    }

    // --- GET-Endpunkte zum Abrufen der gespeicherten Daten ---

    // Gibt alle IstWert-Einträge zurück
    @GetMapping("/ist")
    public List<IstWert> alleIst() {
        logger.info("GET /api/s7/ist aufgerufen");
        return istRepo.findAll();
    }

    // Gibt den neusten IstWert-Eintrag zurück (nach Timestamp sortieren)
    @GetMapping("/ist/latest")
    public IstWert letzterIst() {
        logger.info("GET /api/s7/ist/latest aufgerufen");
        return istRepo.findTopByOrderByTimestampDesc();
    }

    // Gibt alle SollWert-Einträge zurück
    @GetMapping("/soll")
    public List<SollWert> alleSoll() {
        logger.info("GET /api/s7/soll aufgerufen");
        return sollRepo.findAll();
    }

    // Gibt den neusten SollWert-Eintrag zurück (nach Timestamp sortiert)
    @GetMapping("/soll/latest")
    public SollWert letzterSoll() {
        logger.info("GET /api/s7/soll/latest aufgerufen");
        return sollRepo.findTopByOrderByTimestampDesc();
    }

    // Gibt alle DifferenzWert-Einträge zurück
    @GetMapping("/diff")
    public List<DifferenzWert> alleDiff() {
        logger.info("GET /api/s7/diff aufgerufen");
        return diffRepo.findAll();
    }

    // Gibt den neusten DifferenzWert-Eintrag zurück (nach Timestamp sortiert)
    @GetMapping("/diff/latest")
    public DifferenzWert letzterDiff() {
        logger.info("GET /api/s7/diff/latest aufgerufen");
        return diffRepo.findTopByOrderByTimestampDesc();
    }
}
