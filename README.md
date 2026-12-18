# MQTT-SPS-Seminarprojekt

IoT-Prototyp zur Erfassung und Visualisierung von SPS-Daten. Ein Spring-Boot-Dienst empfängt Messwerte einer WAGO 750 und einer Siemens S7-1500 per MQTT und speichert sie in MongoDB. Ein zweiter Dienst stellt die Daten per REST bereit. Ein React-Dashboard zeigt aktuelle und historische Werte; Prometheus und Grafana erfassen Laufzeitmetriken.

## Funktionsumfang

- MQTT-Consumer für WAGO-Status- und S7-Temperaturdaten
- Persistenz der Messwerte in MongoDB
- REST-Endpunkte für aktuelle und historische Daten
- Steuerung der WAGO 750 über REST und MQTT (`Wago750/Control`)
- React-Oberfläche für Lichtstatus, Temperaturwerte und SPS-Modi
- Logging mit SLF4J/Logback
- Spring Boot Actuator, Prometheus und Grafana für Monitoring
- Unit- und Integrationstests mit JUnit 5 und Mockito
- Code-Coverage-Reports mit JaCoCo

## Architektur

![Architektur](docs/architecture.svg)

```mermaid
flowchart LR
    SPS[WAGO 750 / Siemens S7-1500] <-->|MQTT| Broker[MQTT-Broker]
    Broker --> Consumer[Spring Boot MQTT Consumer]
    Consumer --> Mongo[(MongoDB)]
    Mongo --> API[Spring Boot REST Service]
    API --> Frontend[React Frontend]
    Frontend -->|Steuerbefehl| API
    API -->|MQTT Publish| Broker
    Consumer -->|Actuator| Prometheus
    API -->|Actuator| Prometheus[Prometheus]
    Prometheus --> Grafana[Grafana]
```

## Projektstruktur

```text
.
├── mqtt-consumer-projekt/  # MQTT-Empfang und MongoDB-Persistenz
├── mqtt-rest-service/      # REST-API und MQTT-Steuerbefehle
├── mqtt-frontend/          # React-Benutzeroberfläche
├── monitoring/             # Prometheus- und Grafana-Konfiguration
└── insomnia_mqtt_rest_export.json
```

## Voraussetzungen

- Java 21 und Maven 3.9+
- Node.js 18+ und npm
- MongoDB auf `localhost:27017`
- Docker und Docker Compose für das Monitoring
- Zugang zu einem MQTT-Broker

## Konfiguration

Zum Testen einen eigenen MQTT-Broker und eine freigegebene Laborumgebung verwenden.

Der aktuelle Stand liest die MQTT-Zugangsdaten aus Umgebungsvariablen. Vor dem Start in PowerShell setzen:

```powershell
$env:MQTT_BROKER_URL = "tcp://broker.example.com:1883"
$env:MQTT_USERNAME = "your-username"
$env:MQTT_PASSWORD = "your-password"
```

Für das Frontend die Beispieldatei kopieren und bei Bedarf anpassen:

```powershell
Copy-Item mqtt-frontend/.env.example mqtt-frontend/.env
```

## Starten

MongoDB muss zuerst erreichbar sein. Danach die Komponenten jeweils in einem eigenen Terminal starten:

```powershell
cd mqtt-consumer-projekt
mvn spring-boot:run
```

```powershell
cd mqtt-rest-service
mvn spring-boot:run
```

```powershell
cd mqtt-frontend
npm install
npm start
```

Das Frontend läuft standardmäßig auf <http://localhost:3001>, die REST-API auf <http://localhost:8081>.

## Monitoring

```powershell
cd monitoring
docker compose up -d
```

- Prometheus: <http://localhost:9090>
- Grafana: <http://localhost:3000>
- Consumer-Metriken: <http://localhost:8080/actuator/prometheus>
- REST-Service-Metriken: <http://localhost:8081/actuator/prometheus>

## Tests und Code Coverage

```powershell
cd mqtt-consumer-projekt
mvn clean verify
```

```powershell
cd mqtt-rest-service
mvn clean verify
```

Die JaCoCo-Berichte werden anschließend jeweils unter `target/site/jacoco/index.html` erzeugt.

## Sicherheitshinweis

MQTT-Zugangsdaten gehören ausschließlich in Umgebungsvariablen oder eine lokale Secret-Verwaltung. Lokale `.env`-Dateien, Logs, Build-Artefakte und Abhängigkeiten sind über `.gitignore` vom Repository ausgeschlossen.

## Hintergrund

Die ersten Projekt-Commits stammen vom 3. Oktober 2026. Das Projekt entstand im Rahmen des Seminars „Softwarequalität in der komponentenbasierten Entwicklung“ an der Hochschule Bochum. Der Schwerpunkt liegt auf Microservices, MQTT/REST-Integration, Persistenz, Testautomatisierung, Logging und Laufzeit-Monitoring.
