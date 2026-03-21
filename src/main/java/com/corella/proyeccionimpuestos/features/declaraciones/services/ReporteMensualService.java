package com.corella.proyeccionimpuestos.features.declaraciones.services;

import com.corella.proyeccionimpuestos.shared.utils.models.reportes.ReporteMensualResponse;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static com.corella.proyeccionimpuestos.shared.utils.AppConfig.API_URL;

public class ReporteMensualService {
    private final HttpClient clienteHttp = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public ReporteMensualResponse obtenerReporteMensual(String clienteId, int anio) {
        try {
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/reportes-mensuales?cliente_id=" + clienteId + "&anio=" + anio))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());

            if (respuesta.statusCode() == 200 || respuesta.statusCode() == 404) {
                return gson.fromJson(respuesta.body(), ReporteMensualResponse.class);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener reporte mensual: " + e.getMessage());
        }
        return null;
    }
}
