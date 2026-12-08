package com.ejemplo.centromedicopokemon.Clases;

// Representa al entrenador resposable del Pokémon ingresado al centro médico
public class Entrenador {

    private String nombre;  // Nombre del entrenador/a
    private String region;  // Región de origen (ej. Kanto, Jhoto, Sinnoh)
    private String telefono; // Teléfono de contacto (9 dígitos)


    // Constructor para inicializar los datos del entrenador
    public Entrenador(String nombre, String region, String telefono){
        this.nombre = nombre;
        this.region = region;
        this.telefono = telefono;

    }

    public String getNombre() { return nombre; }    // obtiene el nombre del entrenador
    public String getRegion() { return region; }    // obtiene la región del entrenador
    public String getTelefono() { return telefono; }    // obtiene el teléfono de contacto
}
