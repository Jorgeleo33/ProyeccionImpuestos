package com.corella.proyeccionimpuestos;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // ACTUALIZAMOS LA RUTA AQUÍ:
        // OJO a la barrita '/' al inicio de la ruta:
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("/com/corella/proyeccionimpuestos/feature/clientes/pages/lista-clientes.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 1024, 768);
        stage.setTitle("Sistema Tributario - Gestión de Clientes");
        stage.setMaximized(true);

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}