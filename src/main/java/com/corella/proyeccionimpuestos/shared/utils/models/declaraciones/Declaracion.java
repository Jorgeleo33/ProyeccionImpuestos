package com.corella.proyeccionimpuestos.shared.utils.models.declaraciones;

public class Declaracion {
    private String id;
    private String cliente_id;
    private Integer anio;
    private Integer mes;
    private Double ventas;
    private Double compras;
    private Double retencion_iva;
    private Double retencion_renta;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCliente_id() {
        return cliente_id;
    }

    public void setCliente_id(String cliente_id) {
        this.cliente_id = cliente_id;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public Double getVentas() {
        return ventas;
    }

    public void setVentas(Double ventas) {
        this.ventas = ventas;
    }

    public Double getCompras() {
        return compras;
    }

    public void setCompras(Double compras) {
        this.compras = compras;
    }

    public Double getRetencion_iva() {
        return retencion_iva;
    }

    public void setRetencion_iva(Double retencion_iva) {
        this.retencion_iva = retencion_iva;
    }

    public Double getRetencion_renta() {
        return retencion_renta;
    }

    public void setRetencion_renta(Double retencion_renta) {
        this.retencion_renta = retencion_renta;
    }
}
