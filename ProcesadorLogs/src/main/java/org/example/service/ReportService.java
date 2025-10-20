package org.example.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.example.modelos.AppAnalysis;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ReportService {

    private static final Logger LOGGER = Logger.getLogger(ReportService.class.getName());

    // CREAR MAPPER de JSON
    private final ObjectMapper objectMapper;

    // Constructor del servicio (configurar Object mapper una vez)
    public ReportService() {
        objectMapper = new ObjectMapper();

        // Configurar "Pretty-Print" (Formateo)
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    // Escribe la lista de analisis en un JSON

    public void writeJsonReport(List<AppAnalysis> analysisList, String outputFilePath) {

        try {
            objectMapper.writeValue(new File(outputFilePath), analysisList); //

            LOGGER.info("Reporte JSON generado exitosamente en: " + outputFilePath);

            } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error al escribir el archivo JSON: " + outputFilePath, e);
        }

    }

}
