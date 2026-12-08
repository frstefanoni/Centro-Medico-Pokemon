package com.ejemplo.centromedicopokemon.Dao;

import com.ejemplo.centromedicopokemon.Clases.Pokemon;
import java.util.List;


public interface PokemonDAO {
    void insertar(Pokemon p);  // Guarda los pokemones que se vayan registrando en la base de datos
    void modificar(Pokemon p); // Actualiza los datos de los pokemones registrados
    void eliminar(String codigoIngreso);  //Borra un pokémon registrado en la Base de Datos por su código
    List<Pokemon> listarTodos(); // Muestra todos los pokémones registrados en la base de datos
    Pokemon buscarPorCodigo(String codigoIngreso); // Busca un pokémon en la Base de Datos por su código
}



