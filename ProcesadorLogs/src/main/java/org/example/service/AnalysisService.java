package org.example.service;
// IMPORTS POJOS
import org.example.modelos.AppAnalysis;
import org.example.modelos.CrashReports;
import org.example.modelos.UserEvent;

// IMPORTS Colecciones java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Definicion de la clase + metodo (servicio encargado de la logica de negocio)
public class AnalysisService {
    public List<AppAnalysis> analyzeLogs(List<CrashReports> crashes, List<UserEvent> events) {
       Map<String, AppAnalysis> analysisMap = new HashMap<>();

       // Contar crashes
        System.out.println("Procesando " + crashes.size() + " crashes");
        for (CrashReports crash : crashes) {
            String appName = crash.getAppName();

            // Busca la appName, si no existe la crea usando new
            AppAnalysis stats = analysisMap.computeIfAbsent(
                    appName,
                    k -> new AppAnalysis(k, 0, 0, 0.0)); //k es el appname

            // Actualiza contador de crashes
            stats.setTotalCrashes(stats.getTotalCrashes() + 1);
        }

        // CONTAR EVENTOS
        System.out.println("Procesando " + events.size() + " eventos...");
        for (UserEvent event : events) {
            String appName = event.getAppName();
            AppAnalysis stats = analysisMap.computeIfAbsent(
                    appName,
                    k -> new AppAnalysis(k, 0, 0, 0.0)
            );

            // Actualiza el ocntador de eventos
            stats.setTotalEvents(stats.getTotalEvents() + 1);
        }
       // CALCULAR TASA ERROR
        System.out.println("Calculando tasas de error...");
        for (AppAnalysis stats : analysisMap.values()) {

            // Evitar la división por cero
            if (stats.getTotalEvents() > 0) {
                // Forzar división con decimales usando (double)
                double rate = (double) stats.getTotalCrashes() / stats.getTotalEvents();
                // Convertir a porcentaje (ej. 0.5 -> 50.0)
                stats.setErrorRate(rate * 100.0);
            } else {
                // Si no hay eventos, 0% de error (o 100% si hubo crashes)
                stats.setErrorRate(stats.getTotalCrashes() > 0 ? 100.0 : 0.0);
            }
        }

        // DEVOLVER RESULTADO
        return new ArrayList<>(analysisMap.values()); //
    }
}


