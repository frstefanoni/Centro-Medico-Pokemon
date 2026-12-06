module com.ejemplo.centromedicopokemon {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    opens com.ejemplo.centromedicopokemon to javafx.fxml;
    exports com.ejemplo.centromedicopokemon;
    exports com.ejemplo.centromedicopokemon.Ejecutador;
    opens com.ejemplo.centromedicopokemon.Ejecutador to javafx.fxml;
}