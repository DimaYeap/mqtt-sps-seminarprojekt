/*

import React, { useEffect, useState } from "react";

function App() {
  // Zustand für WAGO-Status als Binärliste (z. B. 16 Bits)
  const [wago, setWago] = useState([]);
  const [ist, setIst] = useState(null);     //Letzter Ist-Wert
  const [soll, setSoll] = useState(null);   //Letzter Soll-Wert
  const [diff, setDiff] = useState(null);   //Letzter Differenz-Wert

  // Holt regelmäßig die aktuellen Werte von allen relevanten REST-Endpunkten
  const fetchData = () => {
    fetch("http://localhost:8081/api/wago/latest/binary")
      .then(res => res.ok ? res.json() : Promise.reject("WAGO-API fehlerhaft"))
      .then(data => setWago(data.binary || []))
      .catch(console.error);

    fetch("http://localhost:8081/api/s7/ist/latest")
      .then(res => res.ok ? res.json() : Promise.reject("IST-Wert-API fehlerhaft"))
      .then(data => setIst(data.wert))
      .catch(console.error);

    fetch("http://localhost:8081/api/s7/soll/latest")
      .then(res => res.ok ? res.json() : Promise.reject("SOLL-Wert-API fehlerhaft"))
      .then(data => setSoll(data.wert))
      .catch(console.error);

    fetch("http://localhost:8081/api/s7/diff/latest")
      .then(res => res.ok ? res.json() : Promise.reject("DIFF-Wert-API fehlerhaft"))
      .then(data => setDiff(data.wert))
      .catch(console.error);
  };

  // Sendet einen Steuerbefehl an die WAGO-Steuerung via REST → MQTT
  const sendControl = (mode) => {
  fetch(`http://localhost:8081/api/wago/control/${mode}`, {
    method: "POST"
  })
    .then(res => {
      if (!res.ok) throw new Error("Fehler beim Senden");
      console.log(`🟦 Control-Befehl ${mode} gesendet`);
    })
    .catch(console.error);
};


// Initialer Ladevorgang + automatische Aktualisierung alle 1000ms
  useEffect(() => {
    fetchData(); // initial
    const interval = setInterval(fetchData, 1000); // jede Sekunde
    return () => clearInterval(interval); // Cleanup beim Verlassen der Seite
  }, []);

  return (
    <div style={{ fontFamily: "Arial", padding: "2rem" }}>
      <h1>MQTT Frontend</h1>

      <section>
        <h2>WAGO 750 Lichtstatus</h2>
      {/* Zwei Zeilen mit je 8 Leuchtdioden */


      /*}


        {[0, 1].map(row =>
          <div key={row} style={{ display: "flex", gap: "1rem", marginBottom: "0.5rem" }}>
            {wago.slice(row * 8, row * 8 + 8).reverse().map((bit, index) => (
              <div key={index + row * 8} style={{
                width: "30px",
                height: "30px",
                borderRadius: "50%",
                backgroundColor: bit === 1 ? "gold" : "#fff",
                border: "2px solid #000"
              }} />
            ))}
          </div>
        )}
        <div style={{ display: "flex", gap: "1rem", marginTop: "1rem" }}>
          {[0, 1, 2, 3].map(mode => (
            <button
              key={mode}
              style={{
                backgroundColor: "#2563eb",
                color: "white",
                padding: "0.5rem 1rem",
                border: "none",
                borderRadius: "4px",
                cursor: "pointer"
              }}
              onClick={() => sendControl(mode)}
            >
              SPS Mode {mode}
            </button>
          ))}
        </div>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Siemens S7-1500 Werte</h2>
        <ul>
          <li><strong>Ist-Wert:</strong> {ist !== null ? ist : "–"}</li>
          <li><strong>Soll-Wert:</strong> {soll !== null ? soll : "–"}</li>
          <li><strong>Differenz-Wert:</strong> {diff !== null ? diff : "–"}</li>
        </ul>
      </section>
    </div>
  );
}

export default App;
*/


import React, { useEffect, useState } from "react";

// Liest die Backend-URL aus der .env-Datei
const BACKEND = process.env.REACT_APP_BACKEND || "http://localhost:8081";

function App() {
  const [wago, setWago] = useState([]);
  const [ist, setIst] = useState(null);
  const [soll, setSoll] = useState(null);
  const [diff, setDiff] = useState(null);

  // Datenabruf von allen relevanten Endpunkten
  const fetchData = () => {
    fetch(`${BACKEND}/api/wago/latest/binary`)
      .then(res => res.ok ? res.json() : Promise.reject("WAGO-API fehlerhaft"))
      .then(data => setWago(data.binary || []))
      .catch(console.error);

    fetch(`${BACKEND}/api/s7/ist/latest`)
      .then(res => res.ok ? res.json() : Promise.reject("IST-Wert-API fehlerhaft"))
      .then(data => setIst(data.wert))
      .catch(console.error);

    fetch(`${BACKEND}/api/s7/soll/latest`)
      .then(res => res.ok ? res.json() : Promise.reject("SOLL-Wert-API fehlerhaft"))
      .then(data => setSoll(data.wert))
      .catch(console.error);

    fetch(`${BACKEND}/api/s7/diff/latest`)
      .then(res => res.ok ? res.json() : Promise.reject("DIFF-Wert-API fehlerhaft"))
      .then(data => setDiff(data.wert))
      .catch(console.error);
  };

  // Steuerbefehl senden (z. B. SPS Mode 0–3)
  const sendControl = (mode) => {
    fetch(`${BACKEND}/api/wago/control/${mode}`, {
      method: "POST"
    })
      .then(res => {
        if (!res.ok) throw new Error("Fehler beim Senden");
        console.log(`🟦 Control-Befehl ${mode} gesendet`);
      })
      .catch(console.error);
  };

  // Initialer Ladevorgang + Polling alle 1000 ms
  useEffect(() => {
    fetchData();
    const interval = setInterval(fetchData, 1000);
    return () => clearInterval(interval);
  }, []);

  return (
    <div style={{ fontFamily: "Arial", padding: "2rem" }}>
      <h1>MQTT Frontend</h1>

      <section>
        <h2>WAGO 750 Lichtstatus</h2>
        {[0, 1].map(row =>
          <div key={row} style={{ display: "flex", gap: "1rem", marginBottom: "0.5rem" }}>
            {wago.slice(row * 8, row * 8 + 8).reverse().map((bit, index) => (
              <div key={index + row * 8} style={{
                width: "30px",
                height: "30px",
                borderRadius: "50%",
                backgroundColor: bit === 1 ? "gold" : "#fff",
                border: "2px solid #000"
              }} />
            ))}
          </div>
        )}
        <div style={{ display: "flex", gap: "1rem", marginTop: "1rem" }}>
          {[0, 1, 2, 3].map(mode => (
            <button
              key={mode}
              style={{
                backgroundColor: "#2563eb",
                color: "white",
                padding: "0.5rem 1rem",
                border: "none",
                borderRadius: "4px",
                cursor: "pointer"
              }}
              onClick={() => sendControl(mode)}
            >
              SPS Mode {mode}
            </button>
          ))}
        </div>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Siemens S7-1500 Werte</h2>
        <ul>
          <li><strong>Ist-Wert:</strong> {ist !== null ? ist : "–"}</li>
          <li><strong>Soll-Wert:</strong> {soll !== null ? soll : "–"}</li>
          <li><strong>Differenz-Wert:</strong> {diff !== null ? diff : "–"}</li>
        </ul>
      </section>
    </div>
  );
}

export default App;
