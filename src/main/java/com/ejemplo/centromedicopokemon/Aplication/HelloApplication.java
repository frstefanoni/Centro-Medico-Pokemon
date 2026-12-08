package com.ejemplo.centromedicopokemon.Aplication;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/ejemplo/centromedicopokemon/Vista-Principal.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        scene.getStylesheets().add(getClass().getResource("/com/ejemplo/centromedicopokemon/estilos.css").toExternalForm());
        stage.setTitle("Registro Ficha Medica Pokemon");
        stage.setScene(scene);
        stage.show();
    }
}
// Hay que eliminar esto al final
//para ver vista secundaria
// FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/ejemplo/centromedicopokemon/Vista-Secundaria.fxml"));
//para ver la vista principal
// FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/ejemplo/centromedicopokemon/Vista-Principal.fxml"));
// esto solo lo pongo para verificar que se vea bien las interfaces
