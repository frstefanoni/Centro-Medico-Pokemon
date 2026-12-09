package com.ejemplo.centromedicopokemon.Clases;

// Clase abstracta base: no se instancia directamente, sino a través de PokemonAgua, PokemonTierra y PokemonFantasma
public abstract class Pokemon  implements Diagnosticable {

    // Atributos comunes de identificación y estado clínico del Pokémon
    private String codigoIngreso;
    private String nombre;
    private String naturaleza;
    private double peso;
    private double altura;
    private int saludActual;
    private String estado;

    // Atributos del entrenador responsable del Pokémon
    private String nombreEntrenador;
    private String regionEntrenador;
    private String telefonoEntrenador;

    // Constructor protegido para que las subclases inicialicen los datos comunes
    protected Pokemon(String codigoIngreso, String nombre, String naturaleza, double peso,
                      double altura, int saludActual, String nombreEntrenador, String regionEntrenador,
                      String telefonoEntrenador){


        this.codigoIngreso = codigoIngreso;
        this.nombre = nombre;
        this.naturaleza = naturaleza;
        this.peso = peso;
        this.altura = altura;
        this.saludActual = saludActual;
        this.estado = "Ingresado";
        this.nombreEntrenador = nombreEntrenador;
        this.regionEntrenador = regionEntrenador;
        this.telefonoEntrenador = telefonoEntrenador;
    }

    // Métodos abstractos: cada subclase define su propia regla de cálculo, gravedad y nombre de tipo
    public abstract double calcularCosto(); // Calcula el costo del tratamiento según el tipo y sus condiciones
    public abstract boolean esGrave();      // Determina si el caso clínico es grave según las reglas del tipo
    public abstract String getTipoNombre();

    // Getters y setters para leer o actualizar los atributos desde Centromedico o el controlador
    public String getCodigoIngreso() { return codigoIngreso; }
    public String getNombre() { return nombre; }
    public String getNaturaleza() { return naturaleza; }
    public double getPeso() { return peso; }
    public double getAltura() { return altura; }
    public int getSaludActual() { return saludActual; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getNombreEntrenador() { return nombreEntrenador; }
    public String getTelefonoEntrenador() { return telefonoEntrenador; }
    public String getRegionEntrenador() { return regionEntrenador; }
}
