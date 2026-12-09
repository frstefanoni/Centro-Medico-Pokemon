package com.ejemplo.centromedicopokemon.Clases;

// Subclase concreta de Pokemon para el tipo Fantasma
public class PokemonFantasma extends Pokemon {

    private int nivelTransparencia; // Nivel de transparencia (ej. 0 a 100)
    private boolean maldicionActiva;  // Indica si tiene una maldición activa

    // Constructor: recibe datos comunes + datos propios de PokemonFantasma
    public PokemonFantasma(String codigoIngreso, String nombre, String naturaleza,
                           double peso, double altura, int saludActual,
                           String nombreEntrenador, String regionEntrenador, String telefonoEntrenador,
                           int nivelTransparencia, boolean maldicionActiva) {
        super(codigoIngreso, nombre, naturaleza, peso, altura, saludActual,
                nombreEntrenador, regionEntrenador, telefonoEntrenador); // Inicializa datos de Pokemon
        this.nivelTransparencia = nivelTransparencia;
        this.maldicionActiva = maldicionActiva;
    }

    @Override
    public double calcularCosto() {
        double costo = 15000; // Costo base de atención para pokemon tipo Fantasma
        if (maldicionActiva) costo += 6000;     // Recargo si tiene maldición activa
        if (nivelTransparencia > 80) costo += 2000; // Recargo si la transparencia supera 80
        return costo;
    }

    @Override
    public boolean esGrave() {
        // Se considera grave si tiene maldición activa y transparencia mayor a 90
        return maldicionActiva && nivelTransparencia > 90;
    }

    @Override
    public String getTipoNombre() {
        return "Fantasma"; // Identifica el tipo Fantasma
    }

    public int getNivelTransparencia() { return nivelTransparencia; } // Obtiene nivel de transparencia
    public boolean isMaldicionActiva() { return maldicionActiva; }    // Consulta si tiene maldición activa
}