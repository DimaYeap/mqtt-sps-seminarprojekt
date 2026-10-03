// Package-Struktur des Projekts - diese Klasse liegt im "config"-Package
package de.hochschulebochum.mqttrestservice.config;

// Wichtige Imports für Konfigurationsklassen und Web-Konfiguration
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.lang.NonNull;

/*
 * Konfigurationsklasse für CORS (Cross-Origin Resource Sharing)
 * Ermöglicht es einem Frontend (z. B. React auf localhost:3000), HTTP-Anfragen an dieses Backend
 * zu senden
 */

 // Markiert diese Klasse als Spring-Konfiguration - wird beim Start automatisch geladen
@Configuration
public class CorsConfig {

/*
 * Definiert einen Bean vom Typ WebMvcConfigurer.
 * Dieser wird genutzt, um CORS-Einstellungen (Zugriffsrechte für externe Clients) zu definieren.
 */

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {

    /*
     * Diese Methode konfiguriert die CORS-Regeln (Cross-Origin Resource Sharing).
     * Sie erlaubt Anfragen von hhtp://localhost:3000 an alle Pfade und mit bestimmten
     * HTTP-Methoden.
     */

            @Override
            public void addCorsMappings(@NonNull CorsRegistry registry) {
                //Gilt für alle Pfade des Backends
                registry.addMapping("/**")
                        //Erlaubt Zugriffe vom Lokalen Frontend (z. B. React-App)
                        .allowedOrigins("http://localhost:3000", "http://localhost:3001")
                        //Erlaubte HTTP-Methoden
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        //Alle Header erlaubt
                        .allowedHeaders("*");
            }
        };
    }
}
