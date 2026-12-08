package com.ejemplo.centromedicopokemon.Controller;
import com.ejemplo.centromedicopokemon.Clases.Pokemon; // Modelo base para mostrar en la tabla
import javafx.beans.property.SimpleDoubleProperty;   // Propiedad observable para columnas numéricas decimales
import javafx.beans.property.SimpleIntegerProperty;  // Propiedad observable para columnas numéricas enteras
import javafx.beans.property.SimpleStringProperty;   // Propiedad observable para columnas de texto
import javafx.collections.FXCollections;               // Crea listas observables de JavaFX
import javafx.collections.ObservableList;                // Lista reactiva vinculable al TableView y FilteredList
import javafx.collections.transformation.FilteredList;   // Permite filtrar registros en tiempo real según txtBuscar
import javafx.fxml.FXML;                                 // Enlaza controles y eventos con el FXML
import javafx.fxml.FXMLLoader;                           // Carga Vista-Principal.fxml para volver
import javafx.scene.Parent;                              // Nodo raíz de la escena cargada
import javafx.scene.Scene;                               // Escena de JavaFX
import javafx.scene.control.Button;                      // Control del botón Volver
import javafx.scene.control.TableColumn;                 // Columnas de la tabla de registros
import javafx.scene.control.TableView;                   // Tabla que muestra los Pokémon registrados
import javafx.scene.control.TextField;                   // Campo de búsqueda/filtro
import javafx.stage.Stage;

import java.io.IOException;                              // Manejo de error al cargar el FXML de Vista Principal
import java.util.List;                                   // Lista estándar de elementos Pokemon

public class ControllerSecundario {

    // ================= CONTROLES ENLAZADOS DESDE VISTA-SECUNDARIA.FXML =================
    @FXML private TextField txtBuscar;                      // Campo para filtrar por código, nombre, tipo o estado
    @FXML private TableView<Pokemon> tblRegistrosPokemon;   // Tabla con los Pokémon registrados
    @FXML private Button btnVolver;                         // Botón para regresar a Vista-Principal.fxml
    // Columnas definidas en Vista-Secundaria.fxml
    @FXML private TableColumn<Pokemon, String> colCodigoIngreso;
    @FXML private TableColumn<Pokemon, String> colTipoPokemon;
    @FXML private TableColumn<Pokemon, String> colNombrePokemon;
    @FXML private TableColumn<Pokemon, String> colNombreEntrenador;
    @FXML private TableColumn<Pokemon, String> colEstadoPokemon;
    @FXML private TableColumn<Pokemon, Double> colCostoTratamiento;
    @FXML private TableColumn<Pokemon, String> colGravedad;

    // Lista base y lista filtrada para actualizar la tabla al escribir en txtBuscar
    private final ObservableList<Pokemon> datosBase = FXCollections.observableArrayList();
    private final FilteredList<Pokemon> datosFiltrados = new FilteredList<>(datosBase, p -> true);

    // Se ejecuta automáticamente al cargar Vista-Secundaria.fxml
    @FXML
    public void initialize() {
        configurarColumnas(); // Crea y enlaza las columnas de la tabla si aún no están definidas en el FXML
// Enlaza cada columna del FXML con el dato del Pokemon
        colCodigoIngreso.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCodigoIngreso()));
        colTipoPokemon.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTipoNombre()));
        colNombrePokemon.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));
        colNombreEntrenador.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombreEntrenador()));
        colEstadoPokemon.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado()));
        colCostoTratamiento.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().calcularCosto()).asObject());
        colGravedad.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().esGrave() ? "Sí" : "No"));
        tblRegistrosPokemon.setItems(datosFiltrados); // Asigna la lista filtrable a la tabla

        // Filtra automáticamente cada vez que el usuario escribe en txtBuscar
        if (txtBuscar != null) {
            txtBuscar.textProperty().addListener((obs, textoAnterior, textoNuevo) -> aplicarFiltro(textoNuevo));
        }
    }

    // Permite que ControllerPrincipal (o un DAO) envíe la lista de Pokémon registrados a esta vista
    public void cargarRegistros(List<Pokemon> registros) {
        datosBase.clear();
        if (registros != null) {
            datosBase.addAll(registros);
        }
        aplicarFiltro(txtBuscar != null ? txtBuscar.getText() : "");
    }

    // Filtra por código de ingreso, nombre, tipo o estado clínico
    private void aplicarFiltro(String consulta) {
        String filtro = (consulta == null) ? "" : consulta.trim().toLowerCase();
        datosFiltrados.setPredicate(pokemon -> {
            if (filtro.isEmpty()) {
                return true; // Sin texto de búsqueda, muestra todos los registros
            }
            return pokemon.getCodigoIngreso().toLowerCase().contains(filtro)
                    || pokemon.getNombre().toLowerCase().contains(filtro)
                    || pokemon.getTipoNombre().toLowerCase().contains(filtro)
                    || pokemon.getEstado().toLowerCase().contains(filtro);
        });
    }

    // Configura las columnas básicas en caso de que la tabla esté vacía en el FXML
    private void configurarColumnas() {
        if (!tblRegistrosPokemon.getColumns().isEmpty()) {
            return; // Si ya definiste las columnas en Vista-Secundaria.fxml, respeta esas
        }

        TableColumn<Pokemon, String> colCodigo = new TableColumn<>("Código");
        colCodigo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCodigoIngreso()));

        TableColumn<Pokemon, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));

        TableColumn<Pokemon, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTipoNombre()));

        TableColumn<Pokemon, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado()));

        TableColumn<Pokemon, Integer> colSalud = new TableColumn<>("Salud");
        colSalud.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getSaludActual()).asObject());

        TableColumn<Pokemon, Double> colCosto = new TableColumn<>("Costo ($)");
        colCosto.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().calcularCosto()).asObject());

        tblRegistrosPokemon.getColumns().addAll(colCodigo, colNombre, colTipo, colEstado, colSalud, colCosto);
    }

    // Lógica para volver a Vista-Principal.fxml (enlazada con onAction="#onVolverButton" en el FXML)
    @FXML
    private void onVolverButton() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/ejemplo/centromedicopokemon/Vista-Principal.fxml")
            );
            Parent root = loader.load();

            // Reutiliza la ventana actual si está disponible, o abre una nueva escena
            Stage stage = (btnVolver != null && btnVolver.getScene() != null)
                    ? (Stage) btnVolver.getScene().getWindow()
                    : new Stage();
            stage.setTitle("Centro Médico Pokémon - Vista Principal");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}