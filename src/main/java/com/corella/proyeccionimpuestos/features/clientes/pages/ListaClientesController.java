package com.corella.proyeccionimpuestos.features.clientes.pages;

import com.corella.proyeccionimpuestos.features.clientes.services.ClienteService;

import com.corella.proyeccionimpuestos.shared.utils.models.clientes.Cliente;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert;

import java.util.List;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.Modality;
import com.corella.proyeccionimpuestos.features.clientes.components.ClienteFormController;
import com.corella.proyeccionimpuestos.features.declaraciones.pages.ListaDeclaracionesController;

public class ListaClientesController {

    // 1. Enlazamos las variables gráficas usando los fx:id del archivo FXML
    @FXML
    private TableView<Cliente> tablaClientes;

    @FXML
    private TableColumn<Cliente, String> colCedula;

    @FXML
    private TableColumn<Cliente, String> colNombre;

    @FXML
    private TableColumn<Cliente, String> colTipo;

    private ClienteService clienteService = new ClienteService();

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    // 2. Este método se ejecuta automáticamente al abrir la pantalla
    @FXML
    public void initialize() {
        // Le decimos a cada columna qué variable de la clase Cliente debe mostrar.
        // OJO: Los nombres "cedula", "nombre", "tipo_contribuyente" deben coincidir
        // exactamente con los nombres de las variables en tu clase Cliente.java
        colCedula.setCellValueFactory(new PropertyValueFactory<>("cedula"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo_contribuyente"));
    }

    // 3. El método de tu botón
    @FXML
    protected void onHelloButtonClick() {
        // Pedimos los datos a Laravel
        List<Cliente> lista = clienteService.obtenerClientesDeLaravel();

        // Convertimos la lista normal de Java a una "Lista Observable" (la que entiende JavaFX)
        ObservableList<Cliente> datosParaTabla = FXCollections.observableArrayList(lista);

        // Inyectamos los datos en la tabla gráfica
        tablaClientes.setItems(datosParaTabla);
    }

    @FXML
    protected void onNuevoClienteClick() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/corella/proyeccionimpuestos/feature/clientes/components/cliente-form.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            
            ClienteFormController formController = fxmlLoader.getController();

            Stage stage = new Stage();
            stage.setTitle("Crear Cliente");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);

            formController.setOnSaveCallback(() -> {
                Cliente nuevoCliente = formController.getDatosCliente();
                boolean exito = clienteService.crearClienteEnLaravel(nuevoCliente);
                if (exito) {
                    onHelloButtonClick(); // Recargamos la tabla
                    stage.close();
                } else {
                    mostrarAlerta("Error al Guardar", "No se pudo guardar el cliente en el servidor.", Alert.AlertType.ERROR);
                }
            });

            stage.showAndWait();
        } catch (Exception e) {
            mostrarAlerta("Error de Vista", "No se pudo abrir la ventana de nuevo cliente: " + e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    protected void onEditarClienteClick() {
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Atención", "Debe seleccionar un cliente de la tabla antes de editar.", Alert.AlertType.WARNING);
            return;
        }

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/corella/proyeccionimpuestos/feature/clientes/components/cliente-form.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            
            ClienteFormController formController = fxmlLoader.getController();
            formController.setClienteAEditar(seleccionado);

            Stage stage = new Stage();
            stage.setTitle("Editar Cliente");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);

            formController.setOnSaveCallback(() -> {
                Cliente clienteActualizado = formController.getDatosCliente();
                boolean exito = clienteService.actualizarClienteEnLaravel(clienteActualizado);
                if (exito) {
                    onHelloButtonClick(); // Recargamos la tabla
                    stage.close();
                } else {
                    mostrarAlerta("Error al Actualizar", "No se pudo actualizar el cliente en el servidor.", Alert.AlertType.ERROR);
                }
            });

            stage.showAndWait();
        } catch (Exception e) {
            mostrarAlerta("Error de Vista", "No se pudo abrir la ventana de edición: " + e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    protected void onVerDeclaracionesClick() {
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Atención", "Debe seleccionar un cliente de la tabla para ver sus declaraciones.", Alert.AlertType.WARNING);
            return;
        }

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/corella/proyeccionimpuestos/feature/declaraciones/pages/lista-declaraciones.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            
            ListaDeclaracionesController listController = fxmlLoader.getController();
            listController.setCliente(seleccionado);

            Stage stage = new Stage();
            stage.setTitle("Declaraciones del Cliente");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();
        } catch (Exception e) {
            mostrarAlerta("Error de Vista", "No se pudo abrir la ventana de declaraciones: " + e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }
}