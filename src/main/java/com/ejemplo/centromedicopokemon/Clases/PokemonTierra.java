package com.ejemplo.centromedicopokemon.Clases;

// Subclase concreta de Pokemon para el tipo Tierra
public class PokemonTierra extends Pokemon {

    private int durezaPiel;     // Nivel de dureza de la piel (ej. 1 a 10)
    private boolean enterrado;  // Indica si el Pokémon está enterrado bajo tierra ejemplo: diglet

    // Constructor: recibe datos comunes + datos propios de PokemonTierra
    public PokemonTierra(String codigoIngreso, String nombre, String naturaleza,
                         double peso, double altura, int saludActual,
                         String nombreEntrenador, String regionEntrenador, String telefonoEntrenador,
                         int durezaPiel, boolean enterrado) {
        super(codigoIngreso, nombre, naturaleza, peso, altura, saludActual,
                nombreEntrenador, regionEntrenador, telefonoEntrenador); // Pasa datos comunes a Pokemon
        this.durezaPiel = durezaPiel;
        this.enterrado = enterrado;
    }

    @Override
    public double calcularCosto() {
        double costo = 12000; // Costo base de atención para tipo Tierra
        if (enterrado) costo += 4000; // Recargo si llega enterrado
        if (durezaPiel > 7) costo += 2000; // Recargo si la dureza de piel supera 7
        return costo;
    }

    @Override
    public boolean esGrave() {
        // Se considera grave si está enterrado y su dureza de piel es mayor a 8
        return enterrado && durezaPiel > 8;
    }

    @Override
    public String getTipoNombre() {
        return "Tierra"; // Identifica el tipo Tierra
    }

    public int getDurezaPiel() { return durezaPiel; } // Obtiene dureza de piel
    public boolean isEnterrado() { return enterrado; }    // Consulta si está enterrado
}
