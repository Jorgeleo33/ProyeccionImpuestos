package com.corella.proyeccionimpuestos.features.clientes.services;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import com.corella.proyeccionimpuestos.shared.utils.models.clientes.Cliente;
import com.corella.proyeccionimpuestos.shared.utils.models.clientes.RespuestaCliente;
import com.google.gson.Gson;

import static com.corella.proyeccionimpuestos.shared.utils.AppConfig.API_URL;


public class ClienteService {
    // 1. Creamos el "motor" que hará las peticiones
    private final HttpClient clienteHttp = HttpClient.newHttpClient();
    private final Gson gson = new Gson(); // <-- Instanciamos el traductor

    // Ahora devuelve List<Cliente>
    public List<Cliente> obtenerClientesDeLaravel() {
        try {
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/clientes"))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());

            if (respuesta.statusCode() == 200) {
                // MAGIA: Gson lee el String y lo convierte en tus Records
                RespuestaCliente dataParseada = gson.fromJson(respuesta.body(), RespuestaCliente.class);
                return dataParseada.getData(); // Retornamos solo la lista de clientes
            }
        } catch (Exception e) {
            System.out.println("Hubo un error al conectar con Laravel: " + e.getMessage());
        }

        return List.of(); // Si algo falla, devolvemos una lista vacía para que no explote la app
    }
}
