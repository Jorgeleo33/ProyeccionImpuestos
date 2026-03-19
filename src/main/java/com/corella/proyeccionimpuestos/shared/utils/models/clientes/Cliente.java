package com.corella.proyeccionimpuestos.shared.utils.models.clientes;

public class Cliente {
    public String id;
    public String cedula;
    public String nombre;
    public String tipo_contribuyente;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo_contribuyente() {
        return tipo_contribuyente;
    }

    public void setTipo_contribuyente(String tipo_contribuyente) {
        this.tipo_contribuyente = tipo_contribuyente;
    }
}
