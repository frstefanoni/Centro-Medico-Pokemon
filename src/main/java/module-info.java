module com.ejemplo.centromedicopokemon {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.ejemplo.centromedicopokemon to javafx.fxml;
    exports com.ejemplo.centromedicopokemon;

    opens com.ejemplo.centromedicopokemon.Aplication to javafx.fxml;
    exports com.ejemplo.centromedicopokemon.Aplication;

    opens com.ejemplo.centromedicopokemon.Clases to javafx.fxml;
    exports com.ejemplo.centromedicopokemon.Clases;

    opens com.ejemplo.centromedicopokemon.Controller to javafx.fxml;
    exports com.ejemplo.centromedicopokemon.Controller;

    opens com.ejemplo.centromedicopokemon.Ejecutador to javafx.fxml;
    exports com.ejemplo.centromedicopokemon.Ejecutador;
}