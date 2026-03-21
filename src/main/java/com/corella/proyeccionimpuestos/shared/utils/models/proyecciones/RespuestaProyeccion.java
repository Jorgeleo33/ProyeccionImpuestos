package com.corella.proyeccionimpuestos.shared.utils.models.proyecciones;

public record RespuestaProyeccion(
    boolean success,
    String message,
    ProyeccionData data
) {}
