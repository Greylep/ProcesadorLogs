package org.example;

// Importamos los "moldes" (POJOs) que recibiremos
import org.example.modelos.AppAnalysis;
import org.example.modelos.CrashReports;
import org.example.modelos.UserEvent;

// Importamos los "servicios" (nuestros trabajadores)
import org.example.service.AnalysisService;
import org.example.service.LogParserService;
import org.example.service.ReportService;

// Importamos la colección List
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Definir Constantes
        final String CRASHES_FILE = "crashes.csv";
        final String EVENTS_FILE = "events.csv";
        final String REPORT_FILE = "analysis_report.json";

        System.out.println("--- INICIANDO PROCESO DE LOGS ---");

        // --- 1. Instanciar Servicios ---
        // Creamos los objetos "trabajadores"
        LogParserService parserService = new LogParserService();
        AnalysisService analysisService = new AnalysisService();
        ReportService reportService = new ReportService();

        // --- 2. Ejecutar Proceso ---
        // Envolvemos la lógica principal en un try-catch
        try {
            // PASO A (Leer): Usamos el LogParserService
            System.out.println("Paso 1: Leyendo archivos CSV...");
            List<CrashReports> crashes = parserService.parseCrashReports(CRASHES_FILE);
            List<UserEvent> events = parserService.parseUserEvents(EVENTS_FILE);

            // PASO B (Analizar): Pasamos las listas al AnalysisService
            System.out.println("Paso 2: Analizando datos...");
            List<AppAnalysis> analysis = analysisService.analyzeLogs(crashes, events);

            // PASO C (Escribir): Pasamos el análisis al ReportService
            System.out.println("Paso 3: Escribiendo reporte JSON...");
            reportService.writeJsonReport(analysis, REPORT_FILE);

            System.out.println(" PROCESO COMPLETADO EXITOSAMENTE ");
            System.out.println("Revisa el archivo: " + REPORT_FILE);

        } catch (Exception e) {
            // Un 'catch' general para cualquier error inesperado
            System.err.println("!!! HA OCURRIDO UN ERROR INESPERADO: " + e.getMessage());
            e.printStackTrace(); // Imprime el error completo en rojo
        }
    }
}