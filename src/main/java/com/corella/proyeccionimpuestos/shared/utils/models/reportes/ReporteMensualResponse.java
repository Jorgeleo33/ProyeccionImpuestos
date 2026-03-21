package com.corella.proyeccionimpuestos.shared.utils.models.reportes;

public class ReporteMensualResponse {
    private boolean success;
    private ReporteData data;
    private String message;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public ReporteData getData() {
        return data;
    }

    public void setData(ReporteData data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
