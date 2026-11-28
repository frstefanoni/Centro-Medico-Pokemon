module com.ejemplo.centromedicopokemon {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ejemplo.centromedicopokemon to javafx.fxml;
    exports com.ejemplo.centromedicopokemon;
}