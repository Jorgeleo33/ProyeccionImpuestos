package com.corella.proyeccionimpuestos.features.declaraciones.components;

import com.corella.proyeccionimpuestos.shared.utils.models.declaraciones.Declaracion;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class DeclaracionFormController {

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    @FXML private Label lblTitulo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtMes;
    @FXML private TextField txtVentas;
    @FXML private TextField txtCompras;
    @FXML private TextField txtRetIva;
    @FXML private TextField txtRetRenta;

    private String clienteId;
    private String declaracionId;
    private Runnable onSaveCallback;

    public void setOnSaveCallback(Runnable onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    public void setDeclaracionAEditar(Declaracion declaracion, String clienteId) {
        this.clienteId = clienteId;
        
        if (declaracion != null) {
            this.declaracionId = declaracion.getId();
            this.txtAnio.setText(String.valueOf(declaracion.getAnio()));
            this.txtMes.setText(String.valueOf(declaracion.getMes()));
            this.txtVentas.setText(String.valueOf(declaracion.getVentas()));
            this.txtCompras.setText(String.valueOf(declaracion.getCompras()));
            
            if (declaracion.getRetencion_iva() != null) {
                this.txtRetIva.setText(String.valueOf(declaracion.getRetencion_iva()));
            }
            if (declaracion.getRetencion_renta() != null) {
                this.txtRetRenta.setText(String.valueOf(declaracion.getRetencion_renta()));
            }
            
            if (this.lblTitulo != null) {
                this.lblTitulo.setText("Editar Declaración");
            }
        }
    }

    public Declaracion getDatosDeclaracion() {
        Declaracion d = new Declaracion();
        d.setId(this.declaracionId);
        d.setCliente_id(this.clienteId);
        
        try {
            d.setAnio(Integer.parseInt(txtAnio.getText().trim()));
            d.setMes(Integer.parseInt(txtMes.getText().trim()));
            d.setVentas(Double.parseDouble(txtVentas.getText().trim()));
            d.setCompras(Double.parseDouble(txtCompras.getText().trim()));
            
            if (!txtRetIva.getText().trim().isEmpty()) {
                d.setRetencion_iva(Double.parseDouble(txtRetIva.getText().trim()));
            }
            if (!txtRetRenta.getText().trim().isEmpty()) {
                d.setRetencion_renta(Double.parseDouble(txtRetRenta.getText().trim()));
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Formato Inválido", "Asegúrese de que todos los valores numéricos sean correctos (ej. 1500.50).", Alert.AlertType.ERROR);
            return null;
        }
        
        return d;
    }

    @FXML
    protected void onGuardarClick() {
        if (onSaveCallback != null) {
            onSaveCallback.run();
        }
    }

    @FXML
    protected void onCancelarClick() {
        Stage stage = (Stage) txtAnio.getScene().getWindow();
        stage.close();
    }
}
