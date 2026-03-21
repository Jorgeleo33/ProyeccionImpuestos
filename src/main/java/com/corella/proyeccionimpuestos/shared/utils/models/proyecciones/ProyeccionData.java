package com.corella.proyeccionimpuestos.shared.utils.models.proyecciones;

public record ProyeccionData(
    double ventas_proyectadas,
    double compras_proyectadas,
    RangoAplicado rango_aplicado,
    double impuesto_total_estimado
) {}
