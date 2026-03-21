package com.corella.proyeccionimpuestos.shared.utils.models.reportes;

public class ReporteTotales {
    private Double ventas;
    private Double compras;
    private Double utilidad;
    private Double perdida;
    private Double impuesto;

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

    public Double getUtilidad() {
        return utilidad;
    }

    public void setUtilidad(Double utilidad) {
        this.utilidad = utilidad;
    }

    public Double getPerdida() {
        return perdida;
    }

    public void setPerdida(Double perdida) {
        this.perdida = perdida;
    }

    public Double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(Double impuesto) {
        this.impuesto = impuesto;
    }
}
