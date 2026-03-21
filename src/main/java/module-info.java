module com.corella.proyeccionimpuestos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.google.gson;
    requires itextpdf;

    opens com.corella.proyeccionimpuestos to javafx.fxml;
    opens com.corella.proyeccionimpuestos.features.clientes.pages to javafx.fxml;
    opens com.corella.proyeccionimpuestos.features.clientes.components to javafx.fxml;
    opens com.corella.proyeccionimpuestos.shared.utils.models.clientes to com.google.gson, javafx.base;
    opens com.corella.proyeccionimpuestos.features.declaraciones.pages to javafx.fxml;
    opens com.corella.proyeccionimpuestos.features.declaraciones.components to javafx.fxml;
    opens com.corella.proyeccionimpuestos.shared.utils.models.declaraciones to com.google.gson, javafx.base;
    opens com.corella.proyeccionimpuestos.features.proyecciones.components to javafx.fxml;
    opens com.corella.proyeccionimpuestos.shared.utils.models.proyecciones to com.google.gson, javafx.base;
    opens com.corella.proyeccionimpuestos.shared.utils.errors to com.google.gson;

    exports com.corella.proyeccionimpuestos;
    exports com.corella.proyeccionimpuestos.features.clientes.pages;
    exports com.corella.proyeccionimpuestos.features.proyecciones.components;
}