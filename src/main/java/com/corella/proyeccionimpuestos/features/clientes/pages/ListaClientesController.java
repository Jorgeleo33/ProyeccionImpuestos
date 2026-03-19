package com.corella.proyeccionimpuestos.features.clientes.pages;

import com.corella.proyeccionimpuestos.features.clientes.services.ClienteService;
import com.corella.proyeccionimpuestos.shared.utils.models.clientes.Cliente;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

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
}