/*
 * In dieser Controller-Klasse stelle ich zwei GET-Endpunkte bereit, über die ich per HTTP auf gespeicherte
 * Wago-Statusdaten zugreifen kann. Diese Daten stammen aus eingehenden MQTT-Nachrichten und wurden in der Datenbank persistiert.
 *
 * Der erste Endpunkt (/api/wago/latest) liefert den zuletzt gespeicherten Wago-Status, indem die
 * gesamte Liste geladen und das letzte Element zurückgegeben wird.
 * Der zweite Endpunkt (/api/wago/all) gibt die komplette Liste aller empfangenen Statuswerte zurück.
 * Die Verbindung zur Datenbank erfolgt über ein Repository-Objekt, das per @Autowired automatisch von
 * Spring verwaltet wird.
 *
 * Die Klasse ist mit @RestController annotiert und gibt die Daten direkt als JSON zurück. Die Basis-URL
 * aller Endpunkte lautet /api/wago.
 */

package de.hochschulebochum.mqttconsumer.controller;

import de.hochschulebochum.mqttconsumer.model.WagoStatus;
import de.hochschulebochum.mqttconsumer.repository.WagoStatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wago")
@CrossOrigin
public class WagoStatusController {

    @Autowired
    private WagoStatusRepository wagoRepo;

    @GetMapping("/latest")
    public WagoStatus getLatest() {
        List<WagoStatus> all = wagoRepo.findAll();      // Alle Status-Werte holen
        if (all.isEmpty()) return null;                 // Wenn leer, dann null zurück
        return all.get(all.size() - 1);                 // Sonst letzten Eintrag liefern
    }

    @GetMapping("/all")
    public List<WagoStatus> getAll() {
        return wagoRepo.findAll();                      // Gibt die komplette Liste aller Einträge zurück
    }
}
