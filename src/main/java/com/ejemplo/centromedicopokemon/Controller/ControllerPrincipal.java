package com.ejemplo.centromedicopokemon.Controller;


// import por colocar
import com.ejemplo.centromedicopokemon.Clases.CentroMedico;
import com.ejemplo.centromedicopokemon.Clases.Pokemon;
import com.ejemplo.centromedicopokemon.Clases.PokemonAgua;
import com.ejemplo.centromedicopokemon.Clases.PokemonFantasma;
import com.ejemplo.centromedicopokemon.Clases.PokemonTierra;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ControllerPrincipal {
//Aqui iran todos lo @FXML

// Datos comunes
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> cbNaturaleza;
    @FXML private TextField txtPeso;
    @FXML private TextField txtAltura;
    @FXML private TextField txtSalud;


    // Botones
    @FXML
    private void onRegistrarButton() {}

    @FXML
    private void onEliminarButton() {}

    @FXML
    private void onModificarButton() {}

    @FXML
    private void onLimpiarButton() {}

    // Entrenador
    @FXML private TextField getTxtNombre;
    @FXML private TextField txtEntrenador;
    @FXML private TextField txtRegion;
    @FXML private TextField txtTelefono;


    // Campos de PokemonAgua
    @FXML private TextField paneAgua;
    @FXML private TextField txtHidratacion;
    @FXML private CheckBox chkEnvenenado;


    // Campos de PokemonTierra
    @FXML private TitledPane paneTierra;
    @FXML private TextField txtDureza;
    @FXML private CheckBox chkEnterrado;


    // Campos de PokemonFantasma
    @FXML private TitledPane paneFantasma;
    @FXML private TextField txtTransparencia;
    @FXML private CheckBox chkMaldicion;

    @FXML
    private void onRegistradosButton() {}

}
