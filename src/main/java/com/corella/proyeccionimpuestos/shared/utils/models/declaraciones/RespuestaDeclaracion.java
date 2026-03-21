package com.corella.proyeccionimpuestos.shared.utils.models.declaraciones;

import java.util.List;

public class RespuestaDeclaracion {
    private List<Declaracion> data;

    public List<Declaracion> getData() {
        return data;
    }

    public void setData(List<Declaracion> data) {
        this.data = data;
    }
}
