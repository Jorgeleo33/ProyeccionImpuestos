package com.corella.proyeccionimpuestos.features.declaraciones.pages;

import com.corella.proyeccionimpuestos.features.declaraciones.components.DeclaracionFormController;
import com.corella.proyeccionimpuestos.features.declaraciones.services.DeclaracionService;
import com.corella.proyeccionimpuestos.features.declaraciones.services.ReporteMensualService;
import com.corella.proyeccionimpuestos.shared.utils.models.clientes.Cliente;
import com.corella.proyeccionimpuestos.shared.utils.models.declaraciones.Declaracion;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import com.corella.proyeccionimpuestos.shared.utils.models.reportes.ReporteMensualResponse;
import com.corella.proyeccionimpuestos.shared.utils.models.reportes.ReporteTotales;

import java.util.List;
import java.util.stream.Collectors;

import com.corella.proyeccionimpuestos.features.proyecciones.components.ProyeccionModalController;
import com.corella.proyeccionimpuestos.features.proyecciones.services.ProyeccionService;
import com.corella.proyeccionimpuestos.shared.utils.models.proyecciones.ProyeccionData;

public class ListaDeclaracionesController {

    @FXML
    private Label lblTitulo;

    @FXML
    private TextField txtFiltroAnio;

    @FXML
    private TableView<Declaracion> tablaDeclaraciones;

    @FXML
    private TableColumn<Declaracion, Integer> colAnio;

    @FXML
    private TableColumn<Declaracion, Integer> colMes;

    @FXML
    private TableColumn<Declaracion, Double> colVentas;

    @FXML
    private TableColumn<Declaracion, Double> colCompras;

    @FXML
    private TableColumn<Declaracion, Double> colRetIva;

    @FXML
    private TableColumn<Declaracion, Double> colRetRenta;

    @FXML private Label lblTotalVentas;
    @FXML private Label lblTotalCompras;
    @FXML private Label lblTotalRentRenta;
    @FXML private Label lblTotalRentIva;
    @FXML private Label lblUtilidad;
    @FXML private Label lblPerdida;

    private DeclaracionService declaracionService = new DeclaracionService();
    private ReporteMensualService reporteService = new ReporteMensualService();
    private Cliente clienteActual;
    private List<Declaracion> todasLasDeclaraciones;
    private ProyeccionService proyeccionService = new ProyeccionService();

    @FXML
    public void initialize() {
        colAnio.setCellValueFactory(new PropertyValueFactory<>("anio"));
        colMes.setCellValueFactory(new PropertyValueFactory<>("mes"));
        colVentas.setCellValueFactory(new PropertyValueFactory<>("ventas"));
        colCompras.setCellValueFactory(new PropertyValueFactory<>("compras"));
        colRetIva.setCellValueFactory(new PropertyValueFactory<>("retencion_iva"));
        colRetRenta.setCellValueFactory(new PropertyValueFactory<>("retencion_renta"));
    }

    public void setCliente(Cliente cliente) {
        this.clienteActual = cliente;
        lblTitulo.setText("Declaraciones de: " + cliente.getNombre());
        cargarDeclaraciones();
    }

    @FXML
    public void cargarDeclaraciones() {
        if (clienteActual != null) {
            todasLasDeclaraciones = declaracionService.obtenerDeclaraciones(clienteActual.getId());
            mostrarEnTabla(todasLasDeclaraciones);
        }
    }

    // 1. Modificamos mostrarEnTabla para que sume automáticamente lo que se ve
    private void mostrarEnTabla(List<Declaracion> lista) {
        // Pintamos la tabla
        ObservableList<Declaracion> datosParaTabla = FXCollections.observableArrayList(lista);
        tablaDeclaraciones.setItems(datosParaTabla);

        // ¡MAGIA LOCAL! Sumamos los valores aquí mismo
        double totalVentas = 0.0;
        double totalCompras = 0.0;
        double totalRenta = 0.0;
        double totalIva = 0.0;

        for (Declaracion d : lista) {
            // Si usas double primitivo en tu modelo, esto funciona perfecto.
            totalVentas += d.getVentas();
            totalCompras += d.getCompras();
            totalRenta += d.getRetencion_renta();
            totalIva += d.getRetencion_iva();
        }

        // Calculamos utilidad o pérdida
        double utilidad = totalVentas > totalCompras ? totalVentas - totalCompras : 0.0;
        double perdida = totalCompras > totalVentas ? totalCompras - totalVentas : 0.0;

        // Actualizamos los textos en la pantalla
        lblTotalVentas.setText(String.format("Total Ventas: $%.2f", totalVentas));
        lblTotalCompras.setText(String.format("Total Compras: $%.2f", totalCompras));
        lblTotalRentRenta.setText(String.format("Retencion Renta: $%.2f ", totalRenta));
        lblTotalRentIva.setText(String.format("Retencion Iva: $%.2f", totalIva));
        lblUtilidad.setText(String.format("Utilidad: $%.2f", utilidad));
        lblPerdida.setText(String.format("Pérdida: $%.2f", perdida));
    }

    // 2. Limpiamos onFiltrarClick para que solo filtre la lista y deje que mostrarEnTabla haga el resto
    @FXML
    protected void onFiltrarClick() {
        String textoAnio = txtFiltroAnio.getText().trim();

        if (textoAnio.isEmpty()) {
            // Si está vacío, mostramos todas (y se recalculan los totales de todos los años)
            mostrarEnTabla(todasLasDeclaraciones);
            return;
        }

        try {
            int anioFiltro = Integer.parseInt(textoAnio);

            // Filtramos la lista localmente
            List<Declaracion> filtradas = todasLasDeclaraciones.stream()
                    .filter(d -> d.getAnio() != null && d.getAnio() == anioFiltro)
                    .collect(Collectors.toList());

            // Al pasársela a mostrarEnTabla, la tabla se actualiza y los Labels se suman solitos
            mostrarEnTabla(filtradas);

        } catch (NumberFormatException e) {
            System.out.println("El año debe ser un número válido.");
            mostrarEnTabla(todasLasDeclaraciones);
        }
    }

    private void limpiarTotales() {
        lblTotalVentas.setText("Total Ventas: $0.00");
        lblTotalCompras.setText("Total Compras: $0.00");
        lblUtilidad.setText("Utilidad: $0.00");
        lblPerdida.setText("Pérdida: $0.00");
    }

    @FXML
    protected void onNuevaDeclaracionClick() {
        abrirFormularioModal(null);
    }

    @FXML
    protected void onEditarDeclaracionClick() {
        Declaracion seleccionada = tablaDeclaraciones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta("Atención", "Seleccione una declaración primero para poder editarla.", Alert.AlertType.WARNING);
            return;
        }
        abrirFormularioModal(seleccionada);
    }

    private void abrirFormularioModal(Declaracion aEditar) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/corella/proyeccionimpuestos/feature/declaraciones/components/declaracion-form.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            
            DeclaracionFormController formController = fxmlLoader.getController();
            
            if (aEditar != null) {
                formController.setDeclaracionAEditar(aEditar, clienteActual.getId());
            } else {
                formController.setDeclaracionAEditar(null, clienteActual.getId());
            }

            Stage stage = new Stage();
            stage.setTitle(aEditar == null ? "Nueva Declaración" : "Editar Declaración");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);

            formController.setOnSaveCallback(() -> {
                Declaracion nueva = formController.getDatosDeclaracion();
                if (nueva != null) {
                    try {
                        if (aEditar == null) {
                            declaracionService.crearDeclaracion(nueva);
                        } else {
                            declaracionService.actualizarDeclaracion(nueva);
                        }
                        cargarDeclaraciones();
                        stage.close();
                    } catch (RuntimeException e) {
                        mostrarAlerta("Error al Guardar", e.getMessage(), Alert.AlertType.WARNING);
                    }
                } else {
                    mostrarAlerta("Error de Datos", "No se pudieron obtener los datos.", Alert.AlertType.ERROR);
                }
            });

            stage.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    @FXML
    protected void onProyectarImpuestosClick() {
        if (clienteActual == null) return;

        String textoAnio = txtFiltroAnio.getText().trim();
        if (textoAnio.isEmpty()) {
            mostrarAlerta("Atención", "Debe escribir un año en el filtro para proyectar los impuestos.", Alert.AlertType.WARNING);
            return;
        }

        try {
            int anioProyeccion = Integer.parseInt(textoAnio);
            
            ProyeccionData resultado = proyeccionService.calcularProyeccion(clienteActual.getId(), anioProyeccion);
            if (resultado != null) {
                abrirModalProyeccion(resultado, anioProyeccion);
            } else {
                mostrarAlerta("Error", "No se pudo calcular la proyección para el año " + anioProyeccion + ". Verifique que existan declaraciones de suficientes meses o revise la conexión con el servidor.", Alert.AlertType.ERROR);
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Formato Inválido", "El año debe ser un número válido.", Alert.AlertType.ERROR);
        }
    }

    private void abrirModalProyeccion(ProyeccionData data, int anio) {
        List<Declaracion> filtradas = todasLasDeclaraciones.stream()
                .filter(d -> d.getAnio() != null && d.getAnio() == anio)
                .collect(Collectors.toList());

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/corella/proyeccionimpuestos/feature/proyecciones/components/proyeccion-modal.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            
            ProyeccionModalController controller = fxmlLoader.getController();
            controller.initData(data, clienteActual.getNombre(), anio, filtradas);

            Stage stage = new Stage();
            stage.setTitle("Proyección de Impuestos - " + anio);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();
        } catch (Exception e) {
            mostrarAlerta("Error de Vista", "Ocurrió un error al abrir la ventana de proyección: " + e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }
}
