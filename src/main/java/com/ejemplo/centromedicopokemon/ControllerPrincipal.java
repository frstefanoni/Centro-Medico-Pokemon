package com.ejemplo.centromedicopokemon;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import javax.swing.*;
import javax.swing.text.TabableView;

public class ControllerPrincipal<CentroMedico, Pokemon> {
//Aqui iran todos lo @FXML
    //masisi

// Datos comunes
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> cbNaturaleza;
    @FXML private TextField txtPeso;
    @FXML private TextField txtAltura;
    @FXML private TextField txtSalud;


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


    // Tabla
    @FXML private TabableView tablaPokemon;
    @FXML private TableColumn<Pokemon, String> colCodigo;
    @FXML private TableColumn<Pokemon, String> colNombre;
    @FXML private TableColumn<Pokemon, String> colTipo;
    @FXML private TableColumn<Pokemon, String> colEstado;
    @FXML private TableColumn<Pokemon, String> colCosto;
    @FXML private TableColumn<Pokemon, String> colGrave;

    @FXML private Label lblMensaje;

    private final CentroMedico centro = new CentroMedico();
    private final ObservableList<Pokemon> listaPokemon = FXCollections.observableArrayList();

    @FXML
    public void initialize(){
        cbTipo.setItems(FXCollections.observableArrayList("Agua", "Tierra", "Fantasma"));
        cbNaturaleza.setItems(FXCollections.observableArrayList("Audaz", "Mansa", "Alegre", "Firme"));

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigoIngreso"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getClass().getSimpleName()));
        colCosto.setCellValueFactory(d -> new SimpleStringProperty("$" + d.getValue().calcularCosto));
        colGrave.setCellValueFactory(d  -> SimpleStringProperty(d.getValue().esGrave() ? "Si" : "No"));






    }





}
