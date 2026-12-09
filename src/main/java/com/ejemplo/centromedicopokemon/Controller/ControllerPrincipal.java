package com.ejemplo.centromedicopokemon.Controller;

import com.ejemplo.centromedicopokemon.Clases.CentroMedico;     // Gestor de reglas, límites y estados del centro
import com.ejemplo.centromedicopokemon.Clases.Pokemon;          // Clase abstracta base del modelo
import com.ejemplo.centromedicopokemon.Clases.PokemonAgua;      // Subclase para Pokémon de tipo Agua
import com.ejemplo.centromedicopokemon.Clases.PokemonFantasma;  // Subclase para Pokémon de tipo Fantasma
import com.ejemplo.centromedicopokemon.Clases.PokemonTierra;    // Subclase para Pokémon de tipo Tierra
import javafx.collections.FXCollections;                        // Utilidad para listas observables de JavaFX
import javafx.collections.ObservableList;                         // Lista observable de registros
import javafx.fxml.FXML;                                          // Anotación para enlazar controles y eventos del FXML
import javafx.fxml.FXMLLoader;                                    // Cargador para abrir vistas secundarias FXML
import javafx.scene.Parent;                                       // Nodo raíz de la escena secundaria
import javafx.scene.Scene;                                        // Escena de JavaFX
import javafx.scene.control.*;                                    // Controles: ComboBox, TextField, CheckBox, Button, Alert
import javafx.stage.Stage;                                        // Ventana secundaria
import com.ejemplo.centromedicopokemon.Dao.PokemonDAOImpl;
import java.io.IOException;                                       // Manejo de error al cargar FXML

public class ControllerPrincipal {

    // ================= DATOS COMUNES DEL POKÉMON =================
    @FXML private ComboBox<String> cmbTipo;          // Tipo: Agua, Tierra o Fantasma
    @FXML private TextField txtCodigo;               // Código de ingreso (ej. PK0001)
    @FXML private TextField txtNombrePokemon;        // Nombre del Pokémon
    @FXML private ComboBox<String> cmbNaturaleza;    // Naturaleza: Audaz, Mansa, Alegre o Firme
    @FXML private TextField txtPeso;                 // Peso en kg
    @FXML private TextField txtAltura;               // Altura en m
    @FXML private TextField txtSalud;                // Salud actual
    @FXML private ComboBox<String> cmbEstado;        // Estado clínico

    // ================= CAMPOS ESPECÍFICOS POR TIPO =================
    // Campos de PokemonAgua
    @FXML private TextField txtHidratacion;         // Nivel de hidratación
    @FXML private CheckBox chkEnvenenado;            // Indica si está envenenado

    // Campos de PokemonTierra
    @FXML private TextField txtDureza;               // Dureza de piel
    @FXML private CheckBox chkEnterrado;             // Indica si está enterrado

    // Campos de PokemonFantasma
    @FXML private TextField txtTransparencia;        // Nivel de transparencia
    @FXML private CheckBox chkMaldicion;             // Indica si tiene maldición activa

    // ================= DATOS DEL ENTRENADOR =================
    @FXML private TextField txtNombreEntrenador;     // Nombre del entrenador/a
    @FXML private TextField txtRegion;               // Región del entrenador
    @FXML private TextField txtTelefono;             // Teléfono del entrenador

    // ================= BOTONES =================
    @FXML private Button btnRegistrar;               // Registra un nuevo Pokémon
    @FXML private Button btnEliminar;                // Elimina un Pokémon por código
    @FXML private Button btnModificar;               // Avanza el estado clínico del Pokémon
    @FXML private Button btnLimpiar;                 // Limpia los campos del formulario

    // Gestor del centro médico y lista observable de registros
    private final PokemonDAOImpl dao = new PokemonDAOImpl();
    private final CentroMedico centro = new CentroMedico();
    private final ObservableList<Pokemon> registros = FXCollections.observableArrayList();

    // Se ejecuta automáticamente al cargar Vista-Principal.fxml
    @FXML
    public void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList("Agua", "Tierra", "Fantasma"));
        cmbNaturaleza.setItems(FXCollections.observableArrayList("Audaz", "Mansa", "Alegre", "Firme"));
        cmbEstado.setItems(FXCollections.observableArrayList("Ingresado", "En Tratamiento", "Recuperado", "Alta"));
        try {
            for (Pokemon p : dao.listarTodos()) {
                centro.registros.add(p);
            }
        } catch (RuntimeException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Sin conexión a Base de Datos ",
                    "No se pudo conectar a la base de datos. Los datos no se guardarán.");
        }
        cmbEstado.setValue("Ingresado"); // Todo ingreso nuevo comienza en "Ingresado"

        // Habilita o bloquea los controles específicos según el tipo seleccionado
        cmbTipo.valueProperty().addListener((obs, oldVal, newVal) -> actualizarCamposTipo(newVal));
        actualizarCamposTipo(null);

        registros.setAll(centro.obtenerRegistros());
    }

    // ================= ACCIONES DE BOTONES =================
    @FXML
    private void onRegistrarButton() {
        try {
            String tipo = cmbTipo.getValue();
            if (tipo == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Tipo requerido",
                        "Seleccione el tipo de Pokémon (Agua, Tierra o Fantasma).");
                return;
            }

            // Lee datos comunes y del entrenador desde los campos de la vista
            String codigo = txtCodigo.getText().trim().toUpperCase();
            String nombre = txtNombrePokemon.getText().trim();
            String naturaleza = cmbNaturaleza.getValue();
            double peso = Double.parseDouble(txtPeso.getText().trim());
            double altura = Double.parseDouble(txtAltura.getText().trim());
            int salud = Integer.parseInt(txtSalud.getText().trim());

            String nombreEntrenador = txtNombreEntrenador.getText().trim();
            String regionEntrenador = txtRegion.getText().trim();
            String telefonoEntrenador = txtTelefono.getText().trim();

            // Instancia la subclase correspondiente según el tipo elegido
            Pokemon nuevoPokemon = switch (tipo) {
                case "Agua" -> new PokemonAgua(
                        codigo, nombre, naturaleza, peso, altura, salud,
                        nombreEntrenador, regionEntrenador, telefonoEntrenador,
                        Integer.parseInt(txtHidratacion.getText().trim()),
                        chkEnvenenado.isSelected()
                );
                case "Tierra" -> new PokemonTierra(
                        codigo, nombre, naturaleza, peso, altura, salud,
                        nombreEntrenador, regionEntrenador, telefonoEntrenador,
                        Integer.parseInt(txtDureza.getText().trim()),
                        chkEnterrado.isSelected()
                );
                case "Fantasma" -> new PokemonFantasma(
                        codigo, nombre, naturaleza, peso, altura, salud,
                        nombreEntrenador, regionEntrenador, telefonoEntrenador,
                        Integer.parseInt(txtTransparencia.getText().trim()),
                        chkMaldicion.isSelected()
                );
                default -> null;
            };

            // Envía el registro a CentroMedico para validar reglas y límites
            String resultado = centro.registrarPokemon(nuevoPokemon);
            if ("OK".equals(resultado)) {
                dao.insertar(nuevoPokemon);
                registros.setAll(centro.obtenerRegistros());
                String resumen = "Pokémon registrado: " + nuevoPokemon.getNombre()
                        + " (" + nuevoPokemon.getCodigoIngreso() + ")"
                        + "\nTipo: " + nuevoPokemon.getTipoNombre()
                        + "\nEstado inicial: " + nuevoPokemon.getEstado()
                        + "\nCosto tratamiento: $" + nuevoPokemon.calcularCosto()
                        + "\nGravedad: " + (nuevoPokemon.esGrave() ? "Grave" : "No grave");
                onLimpiarButton();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Registro exitoso", resumen);
            } else {
                mostrarAlerta(Alert.AlertType.ERROR, "No se pudo registrar", resultado);
            }
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de formato",
                    "Ingrese números válidos en peso, altura, salud y el campo numérico del tipo elegido.");
        }
    }

    @FXML
    private void onModificarButton() {
        String codigo = txtCodigo.getText().trim().toUpperCase();
        if (codigo.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Modificar estado",
                    "Ingrese el código del Pokémon para avanzar su estado (Ingresado → En Tratamiento → Recuperado → Alta).");
            return;
        }

        Pokemon encontrado = buscarPorCodigo(codigo);
        if (encontrado == null) {
            mostrarAlerta(Alert.AlertType.ERROR, "No encontrado",
                    "No existe ningún Pokémon registrado con el código " + codigo + ".");
            return;
        }

        String resultado = centro.avanzarEstado(encontrado);
        if ("OK".equals(resultado)) {
            dao.modificar(encontrado);
            cmbEstado.setValue(encontrado.getEstado());
            registros.setAll(centro.obtenerRegistros());
            mostrarAlerta(Alert.AlertType.INFORMATION, "Estado actualizado",
                    "Nuevo estado de " + encontrado.getNombre() + ": " + encontrado.getEstado());
        } else {
            mostrarAlerta(Alert.AlertType.WARNING, "Estado actual", resultado);
        }
    }

    @FXML
    private void onEliminarButton() {
        String codigo = txtCodigo.getText().trim().toUpperCase();
        if (codigo.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Eliminar registro",
                    "Ingrese el código del Pokémon que desea eliminar.");
            return;
        }

        Pokemon encontrado = buscarPorCodigo(codigo);
        if (encontrado == null) {
            mostrarAlerta(Alert.AlertType.ERROR, "No encontrado",
                    "No existe ningún Pokémon registrado con el código " + codigo + ".");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Está seguro de eliminar al Pokémon " + encontrado.getNombre() + " (" + codigo + ")?");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return;
        }
        dao.eliminar(codigo);
        centro.eliminarPokemon(encontrado);
        registros.setAll(centro.obtenerRegistros());
        onLimpiarButton();
        mostrarAlerta(Alert.AlertType.INFORMATION, "Registro eliminado",
                "Se eliminó el Pokémon con código " + codigo + ".");
    }

    @FXML
    private void onLimpiarButton() {
        cmbTipo.setValue(null);
        txtCodigo.clear();
        txtNombrePokemon.clear();
        cmbNaturaleza.setValue(null);
        txtPeso.clear();
        txtAltura.clear();
        txtSalud.clear();
        cmbEstado.setValue("Ingresado");

        txtHidratacion.clear();
        chkEnvenenado.setSelected(false);
        txtDureza.clear();
        chkEnterrado.setSelected(false);
        txtTransparencia.clear();
        chkMaldicion.setSelected(false);

        txtNombreEntrenador.clear();
        txtRegion.clear();
        txtTelefono.clear();

        actualizarCamposTipo(null);
    }

    @FXML
    private void onRegistradosButton() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/ejemplo/centromedicopokemon/Vista-Secundaria.fxml"));
            Parent root = loader.load();

            // Pasa los registros a la tabla
            ControllerSecundario ctrl = loader.getController();
            ctrl.cargarRegistros(centro.obtenerRegistros());

            // Cambia la escena en la misma ventana
            Stage stage = (Stage) btnRegistrar.getScene().getWindow();
            stage.setScene(new Scene(root, 800, 600));
            stage.getScene().getStylesheets().add(
                    getClass().getResource("/com/ejemplo/centromedicopokemon/estilos.css").toExternalForm());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ================= MÉTODOS AUXILIARES =================
    private void actualizarCamposTipo(String tipo) {
        boolean esAgua = "Agua".equals(tipo);
        boolean esTierra = "Tierra".equals(tipo);
        boolean esFantasma = "Fantasma".equals(tipo);

        txtHidratacion.setDisable(!esAgua);
        chkEnvenenado.setDisable(!esAgua);

        txtDureza.setDisable(!esTierra);
        chkEnterrado.setDisable(!esTierra);

        txtTransparencia.setDisable(!esFantasma);
        chkMaldicion.setDisable(!esFantasma);
    }

    private Pokemon buscarPorCodigo(String codigo) {
        for (Pokemon p : centro.obtenerRegistros()) {
            if (p.getCodigoIngreso().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
