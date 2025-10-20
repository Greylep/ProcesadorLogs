package org.example.service;

// Imports POJOs
import org.example.modelos.CrashReports;
import org.example.modelos.UserEvent;

// Imports Apache
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

// Imports Java leer archivos
import java.io.FileReader;
import java.io.Reader;
import java.io.IOException;


// Imports colecciones Java
import java.util.ArrayList; // tipo de lista que vamos a usar
import java.util.List;      // interfaz de la lista

// Imports Logger Java
import java.util.logging.Level;
import java.util.logging.Logger; // clase que registra logs

// Creacion del logger
public class LogParserService {

        // Constantes
        private static final Logger LOGGER = Logger.getLogger(LogParserService.class.getName());
        // Creacion del objeto con formato CSV
        private final CSVFormat CSV_FORMAT = CSVFormat.DEFAULT.builder()
                .setDelimiter(';')
                .setQuote(null)
                .setHeader()
                .setSkipHeaderRecord(true)
                .setTrim(true)
                .setIgnoreSurroundingSpaces(true)
                .setAllowMissingColumnNames(true)
                .build();
// METODO CRASHES

public List<CrashReports> parseCrashReports(String filepath) {
    // Crear lista de resultado
    List<CrashReports> reports = new ArrayList<>();
    try (Reader reader = new FileReader(filepath);
         CSVParser parser = new CSVParser(reader, CSV_FORMAT)) {

        // Mensaje del log
        LOGGER.info("Parseando archivo de crashes: " + filepath);

        for (CSVRecord record : parser) {
            CrashReports report = new CrashReports();
            report.setTimestamp(record.get("timestamp"));
            report.setAppName(record.get("appName"));
            report.setErrorCode(record.get("errorCode"));
            report.setErrorMessage(record.get("errorMessage"));
            report.setStackTrace(record.get("stackTrace"));
            report.setDeviceModel(record.get("deviceModel"));
            report.setOsVersion(record.get("osVersion"));

            reports.add(report);
        }
    } catch (IOException e) {
        LOGGER.log(Level.SEVERE, "Error al leer archivo de crashes" + filepath, e);
    }
    LOGGER.info("Se cargaron " + reports.size() + "  reportes de crashes") ;
    return reports;
}

// METODO para eventos
public List<UserEvent> parseUserEvents(String filepath) {
List<UserEvent> events = new ArrayList<>();

try (Reader reader = new FileReader(filepath);
     CSVParser parser = new CSVParser(reader, CSV_FORMAT)) {
    LOGGER.info("Parseando archivo de eventos: " + filepath);

    for (CSVRecord record : parser) {
        UserEvent event = new UserEvent();
        event.setTimestamp(record.get("timestamp"));
        event.setAppName(record.get("appName"));
        event.setEventType(record.get("eventType"));
        event.setUserId(record.get("userId"));
        event.setSessionId(record.get("sessionId"));
        event.setEventData(record.get("eventData"));

        events.add(event);
    }

    } catch (IOException e) {
        //Manejo de excepciones
         LOGGER.log(Level.SEVERE, "Error al leer archivo de eventos" + filepath, e);
    }
    LOGGER.info("Se cargaron " + events.size() + "  reportes de eventos");
    return events;
    }
}

