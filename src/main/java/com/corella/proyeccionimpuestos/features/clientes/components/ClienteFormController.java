package com.corella.proyeccionimpuestos.features.clientes.components;

import com.corella.proyeccionimpuestos.shared.utils.models.clientes.Cliente;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ClienteFormController {

    @FXML
    private Label lblTitulo;

    @FXML
    private TextField txtCedula;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtTipoContribuyente;


    private Runnable onSaveCallback;
    private String clienteId;

    public void setOnSaveCallback(Runnable onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    public void setClienteAEditar(Cliente cliente) {
        this.clienteId = cliente.getId();
        this.txtCedula.setText(cliente.getCedula());
        this.txtNombre.setText(cliente.getNombre());
        this.txtTipoContribuyente.setText(cliente.getTipo_contribuyente());
        if (this.lblTitulo != null) {
            this.lblTitulo.setText("Editar Cliente");
        }
    }

    public Cliente getDatosCliente() {
        Cliente cliente = new Cliente();
        cliente.setId(clienteId);
        cliente.setCedula(txtCedula.getText());
        cliente.setNombre(txtNombre.getText());
        cliente.setTipo_contribuyente(txtTipoContribuyente.getText());
        return cliente;
    }

    @FXML
    protected void onGuardarClick() {
        if (onSaveCallback != null) {
            onSaveCallback.run();
        }
    }

    @FXML
    protected void onCancelarClick() {
        // Cerramos la ventana modal
        Stage stage = (Stage) txtCedula.getScene().getWindow();
        stage.close();
    }
}
