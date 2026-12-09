package com.ejemplo.centromedicopokemon.Clases;

// Representa al entrenador o entrenadora responsable de los Pokémon ingresados
public class Entrenador {

    private int id;          // Identificador único (útil para Base de Datos / DAO; 0 si aún no tiene asignado)
    private String nombre;   // Nombre del entrenador/a
    private String region;   // Región de origen del entrenador
    private String telefono; // Teléfono de contacto (9 dígitos)

    // Constructor sin id: útil al crear el objeto directamente desde el formulario de la vista
    public Entrenador(String nombre, String region, String telefono) {
        this.nombre = nombre;
        this.region = region;
        this.telefono = telefono;
    }

    // Constructor con id: útil al leer o guardar registros desde la base de datos / DAO
    public Entrenador(int id, String nombre, String region, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.region = region;
        this.telefono = telefono;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

}