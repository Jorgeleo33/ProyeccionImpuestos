module com.corella.proyeccionimpuestos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.google.gson;


    opens com.corella.proyeccionimpuestos to javafx.fxml;
    opens com.corella.proyeccionimpuestos.shared.utils.models.clientes to com.google.gson, javafx.base; // <-- ¡AÑADE javafx.base AQUÍ!
    exports com.corella.proyeccionimpuestos;
    exports com.corella.proyeccionimpuestos.features.clientes.pages;
    opens com.corella.proyeccionimpuestos.features.clientes.pages to javafx.fxml;
}