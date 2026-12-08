package com.ejemplo.centromedicopokemon.Clases;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Clase gestora del centro médico: controla registros, validaciones, límites y estados
public class CentroMedico {


    // Orden válido de estados clínicos del Pokémon
    private static  final List<String> ESTADOS_ORDEN = List.of("Ingresado", "En Tratamiento", "Recuperado", "Alta" );

    // Lista en memoria de Pokémon resgistrados en el centro
    public final List<Pokemon> registros = new ArrayList<>();

    // Devuelve una vista de solo lectura de los Pokémon registrados
    public List<Pokemon> obtenerRegistros() {
        return Collections.unmodifiableList(registros);
    }

    // Valida y registra un nuevo Pokémon; devuelve "OK" si se guarda o un mensaje de error

}
