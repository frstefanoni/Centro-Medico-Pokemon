package com.ejemplo.centromedicopokemon.Clases;

// Subclase concreta de Pokemon para el tipo Agua
public class PokemonAgua extends Pokemon {

    private int nivelHidratacion; // Porcentaje o nivel de hidratación del Pokémon de Agua
    private boolean envenenado;   // Indica si el Pokémon Esta en estado envenenado

    // Constructor: recibe datos comunes + datos propios de PokemonAgua
    public PokemonAgua(String codigoIngreso, String nombre, String naturaleza,
                       double peso, double altura, int saludActual,
                       String nombreEntrenador, String regionEntrenador, String telefonoEntrenador,
                       int nivelHidratacion, boolean envenenado) {
        super(codigoIngreso, nombre, naturaleza, peso, altura, saludActual,
                nombreEntrenador, regionEntrenador, telefonoEntrenador); // Inicializa atributos heredados
        this.nivelHidratacion = nivelHidratacion;
        this.envenenado = envenenado;
    }

    @Override
    public double calcularCosto() {
        double costo = 10000; // Costo base de atención para  Pokemon tipo Agua
        if (envenenado) costo += 5000;       // Recargo si está envenenado
        if (nivelHidratacion < 30) costo += 3000; // Recargo si la hidratación es baja
        return costo;
    }

    @Override
    public boolean esGrave() {
        // Se considera grave si está envenenado y su hidratación está por debajo de 20
        return envenenado && nivelHidratacion < 20;
    }

    @Override
    public String getTipoNombre() {
        return "Agua"; // Identifica el tipo para mostrarlo o validar límites
    }

    public int getNivelHidratacion() { return nivelHidratacion; } // Obtiene nivel de hidratación
    public boolean isEnvenenado() { return envenenado; }           // Consulta si está envenenado
}
