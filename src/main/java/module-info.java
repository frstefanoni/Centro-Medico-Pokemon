module com.ejemplo.centromedicopokemon {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;


    opens com.ejemplo.centromedicopokemon.Aplication to javafx.fxml;
    exports com.ejemplo.centromedicopokemon.Aplication;

    opens com.ejemplo.centromedicopokemon.Clases to javafx.fxml;
    exports com.ejemplo.centromedicopokemon.Clases;

    opens com.ejemplo.centromedicopokemon.Controller to javafx.fxml;
    exports com.ejemplo.centromedicopokemon.Controller;

    opens com.ejemplo.centromedicopokemon.Ejecutador to javafx.fxml;
    exports com.ejemplo.centromedicopokemon.Ejecutador;

    opens com.ejemplo.centromedicopokemon.Dao to javafx.fxml;
    exports com.ejemplo.centromedicopokemon.Dao;
}