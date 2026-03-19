package com.corella.proyeccionimpuestos.shared.utils.models.clientes;

import java.util.List;

public class RespuestaCliente {
    public String message;
    public List<Cliente> data;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<Cliente> getData() {
        return data;
    }

    public void setData(List<Cliente> data) {
        this.data = data;
    }
}
