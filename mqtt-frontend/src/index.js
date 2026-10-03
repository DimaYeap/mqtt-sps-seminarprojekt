// Importiert das React-Framework
import React from "react";

// Importiert das ReactDOM-Modul für DOM-Manipulation
import ReactDOM from "react-dom/client";

// Importiert die Haupt-Komponente deiner Anwendung
import App from "./App";

// Erstellt die Root-Instanz basierend auf dem <div id="root"> im HTML
const root = ReactDOM.createRoot(document.getElementById("root"));

// Rendert die React-Komponente <App /> in das Root-DOM-Element
root.render(<App />);
