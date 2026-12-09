package com.ejemplo.centromedicopokemon.Clases;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Clase gestora del centro médico: Controla Los registros, validaciones, límites y estados de los Pokemon
public class CentroMedico {


    // Orden válido de estados clínicos del Pokémon
    private static  final List<String> ESTADOS_ORDEN = List.of("Ingresado", "En Tratamiento", "Recuperado", "Alta" );

    // Lista de memoria que contiene los Pokémon registrados en el Centro Medico
    public final List<Pokemon> registros = new ArrayList<>();

    // Devuelve una vista de solo lectura de los Pokémon registrados
    public List<Pokemon> obtenerRegistros() {
        return Collections.unmodifiableList(registros);
    }

    // Valida y registra un nuevo Pokémon; Muestra un mesaje de "OK" si se guarda o un mensaje de error si no
    public String registrarPokemon(Pokemon pokemon) {
        if (pokemon == null) {
            return "Debe ingresar los datos del Pokémon.";
        }

        // Validación de campos obligatorios y rangos comunes del pokemon
        if (esVacio(pokemon.getNombre()) || esVacio(pokemon.getNaturaleza())) {
            return "El nombre y la naturaleza del Pokémon son obligatorios y no pueden estar vacios.";
        }
        if (!List.of("Audaz", "Mansa", "Alegre", "Firme").contains(pokemon.getNaturaleza())) {
            return "La naturaleza debe ser Audaz, Mansa, Alegre o Firme.";
        }
        if (pokemon.getPeso() < 0.1 || pokemon.getPeso() > 999.9) {
            return "El peso debe estar entre 0.1 y 999.9 kg.";
        }
        if (pokemon.getAltura() < 0.1 || pokemon.getAltura() > 15.0) {
            return "La altura debe estar entre 0.1 y 15.0 m.";
        }
        if (pokemon.getSaludActual() < 0 || pokemon.getSaludActual() > 999) {
            return "La salud actual debe estar entre 0 y 999.";
        }
        if (esVacio(pokemon.getNombreEntrenador()) || esVacio(pokemon.getRegionEntrenador())) {
            return "El nombre y la región del entrenador son obligatorios y no pueden estar vacios.";
        }
        if (pokemon.getTelefonoEntrenador() == null || !pokemon.getTelefonoEntrenador().matches("[0-9]{9}")) {
            return "El teléfono del entrenador debe tener exactamente 9 dígitos.";
        }

        // Validación de formato y unicidad del código de ingreso (2 letras mayúsculas + 4 dígitos)
        String codigo = pokemon.getCodigoIngreso();
        if (codigo == null || !codigo.matches("[A-Z]{2}[0-9]{4}")) {
            return "El código de ingreso debe tener al menos 2 letras mayúsculas al inicio y 4 dígitos al final (ej. PK0001).";
        }
        for (Pokemon actual : registros) {
            if (actual.getCodigoIngreso().equalsIgnoreCase(codigo)) {
                return "El código de ingreso ya existe y no puede repetirse.";
            }
        }

        // Límite máximo de 5 Pokémon por entrenador
        int porEntrenador = 0;
        for (Pokemon actual : registros) {
            if (actual.getNombreEntrenador().equalsIgnoreCase(pokemon.getNombreEntrenador())) {
                porEntrenador++;
            }
        }
        if (porEntrenador >= 5) {
            return "El entrenador ya alcanzó el límite máximo de 5 Pokémon registrados en el Centro Medico.";
        }

        // Límite máximo de 6 Pokémon activos (sin estado "Alta") por tipo
        int activosMismoTipo = 0;
        for (Pokemon actual : registros) {
            if (actual.getClass().equals(pokemon.getClass())
                    && !"Alta".equalsIgnoreCase(actual.getEstado())) {
                activosMismoTipo++;
            }
        }
        if (activosMismoTipo >= 6) {
            return "Se alcanzó el máximo de 6 Pokémon activos (sin Alta) para el tipo " + pokemon.getTipoNombre() + ".";
        }

        // Todo Pokémon nuevo inicia en estado "Ingresado" y se agrega a la lista
        pokemon.setEstado("Ingresado");
        registros.add(pokemon);
        return "OK";
    }

    // Avanza al siguiente estado en orden; devuelve "OK" o un mensaje si ya llegó a "Alta"
    public String avanzarEstado(Pokemon pokemon) {
        if (pokemon == null || !registros.contains(pokemon)) {
            return "Seleccione un Pokémon registrado.";
        }
        int indiceActual = ESTADOS_ORDEN.indexOf(pokemon.getEstado());
        if (indiceActual < 0 || indiceActual >= ESTADOS_ORDEN.size() - 1) {
            return "El Pokémon ya se encuentra en estado Alta.";
        }
        String siguienteEstado = ESTADOS_ORDEN.get(indiceActual + 1);
        pokemon.setEstado(siguienteEstado);
        return "OK";
    }

    // Elimina un registro existente de la lista
    public void eliminarPokemon(Pokemon pokemon) {
        registros.remove(pokemon);
    }

    // Verifica si un texto viene nulo o solo con espacios
    private boolean esVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}