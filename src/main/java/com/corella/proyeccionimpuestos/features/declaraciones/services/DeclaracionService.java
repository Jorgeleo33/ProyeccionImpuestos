package com.corella.proyeccionimpuestos.features.declaraciones.services;

import com.corella.proyeccionimpuestos.shared.utils.errors.RespuestError;
import com.corella.proyeccionimpuestos.shared.utils.models.declaraciones.Declaracion;
import com.corella.proyeccionimpuestos.shared.utils.models.declaraciones.RespuestaDeclaracion;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import static com.corella.proyeccionimpuestos.shared.utils.AppConfig.API_URL;

public class DeclaracionService {
    private final HttpClient clienteHttp = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public List<Declaracion> obtenerDeclaraciones(String clienteId) {
        try {
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/declaraciones?cliente_id=" + clienteId))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());

            if (respuesta.statusCode() == 200) {
                RespuestaDeclaracion dataParseada = gson.fromJson(respuesta.body(), RespuestaDeclaracion.class);
                return dataParseada.getData();
            }
        } catch (Exception e) {
            System.out.println("Error al obtener declaraciones: " + e.getMessage());
        }
        return List.of();
    }
    
    // As per user's PHP code: getByClienteAndYear is a method, but the standard API resource route might not have it.
    // If we assume a generic route allows filtering, we use it; else we fetch all and filter in frontend.
    // We will fetch all and filter in frontend to ensure compatibility.

    public void crearDeclaracion(Declaracion declaracion) throws RuntimeException {
        try {
            String jsonBody = gson.toJson(declaracion);
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/declaraciones"))
                    .header("Accept", "application/json")
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());

            if (respuesta.statusCode() != 201) {
                RespuestError error = gson.fromJson(respuesta.body(), RespuestError.class);
                throw new RuntimeException(error.getMessage());
            }
        } catch (RuntimeException e) {
            throw e; // re-lanza para que llegue al controller
        } catch (Exception e) {
            throw new RuntimeException("Error de conexión con el servidor");
        }
    }

    public boolean actualizarDeclaracion(Declaracion declaracion) {
        try {
            String jsonBody = gson.toJson(declaracion);
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/declaraciones/" + declaracion.getId()))
                    .header("Accept", "application/json")
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());

            return respuesta.statusCode() == 200;
        } catch (Exception e) {
            System.out.println("Error al actualizar la declaracion: " + e.getMessage());
        }
        return false;
    }
}
