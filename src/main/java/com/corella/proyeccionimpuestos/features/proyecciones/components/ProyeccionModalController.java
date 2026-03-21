package com.corella.proyeccionimpuestos.features.proyecciones.components;

import com.corella.proyeccionimpuestos.features.proyecciones.services.ProyeccionService;
import com.corella.proyeccionimpuestos.shared.utils.models.proyecciones.ProyeccionData;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.util.List;
import com.corella.proyeccionimpuestos.shared.utils.models.declaraciones.Declaracion;

public class ProyeccionModalController {

    @FXML private Label lblTitulo;
    @FXML private Label lblCliente;
    @FXML private Label lblVentas;
    @FXML private Label lblCompras;
    @FXML private Label lblFraccionBase;
    @FXML private Label lblPorcentaje;
    @FXML private Label lblImpuesto;
    @FXML private Label lblMensaje;

    private ProyeccionData datosReales;
    private String nombreCliente;
    private int anio;
    private List<Declaracion> declaracionesAnio;
    private ProyeccionService service = new ProyeccionService();

    public void initData(ProyeccionData data, String nombreCliente, int anio, List<Declaracion> declaracionesAnio) {
        this.datosReales = data;
        this.nombreCliente = nombreCliente;
        this.anio = anio;
        this.declaracionesAnio = declaracionesAnio;

        lblTitulo.setText("Proyección de Impuestos - " + anio);
        lblCliente.setText("Cliente: " + nombreCliente);
        lblVentas.setText(String.format("Ventas Proyectadas: $%.2f", data.ventas_proyectadas()));
        lblCompras.setText(String.format("Compras Proyectadas: $%.2f", data.compras_proyectadas()));
        
        if (data.rango_aplicado() != null) {
            lblFraccionBase.setText(String.format("  Fracción Básica: $%.2f", data.rango_aplicado().fraccion_base()));
            lblPorcentaje.setText(String.format("  Porcentaje Exceso: %.0f%%", data.rango_aplicado().porcentaje() * 100));
        } else {
            lblFraccionBase.setText("  Fracción Básica: N/A");
            lblPorcentaje.setText("  Porcentaje Exceso: N/A");
        }

        lblImpuesto.setText(String.format("Impuesto Total Estimado: $%.2f", data.impuesto_total_estimado()));
    }

    @FXML
    protected void onDescargarPdfClick() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Guardar Reporte Proyección");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos PDF (*.pdf)", "*.pdf"));
        fileChooser.setInitialFileName("Proyeccion-" + nombreCliente.replaceAll("\\s+", "_") + "-" + anio + ".pdf");
        
        Stage stage = (Stage) lblTitulo.getScene().getWindow();
        File destFile = fileChooser.showSaveDialog(stage);
        
        if (destFile != null) {
            boolean exito = service.generarPdfProyeccion(datosReales, nombreCliente, anio, destFile, declaracionesAnio);
            if (exito) {
                lblMensaje.setStyle("-fx-text-fill: #4CAF50;");
                lblMensaje.setText("PDF generado correctamente: " + destFile.getName());
            } else {
                lblMensaje.setStyle("-fx-text-fill: #E91E63;");
                lblMensaje.setText("Error al generar el PDF.");
            }
        }
    }

    @FXML
    protected void onCerrarClick() {
        Stage stage = (Stage) lblTitulo.getScene().getWindow();
        stage.close();
    }
}
