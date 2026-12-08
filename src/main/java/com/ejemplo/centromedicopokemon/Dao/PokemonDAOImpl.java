package com.ejemplo.centromedicopokemon.Dao;

import com.ejemplo.centromedicopokemon.Clases.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Implementación del dao
public class PokemonDAOImpl implements PokemonDAO {

    // Busca un Entrenador en la Base de Datos si es que esta registrado y si no existe, lo crea y devuelve su id
    private int obtenerOCrearEntrenador(Connection conn, Pokemon p) throws SQLException {

        PreparedStatement buscar = conn.prepareStatement(
                "SELECT id_entrenador FROM entrenador WHERE nombre=? AND region=? AND telefono=?");
        buscar.setString(1, p.getNombreEntrenador());
        buscar.setString(2, p.getRegionEntrenador());
        buscar.setString(3, p.getTelefonoEntrenador());
        ResultSet rs = buscar.executeQuery();
        if (rs.next()) return rs.getInt("id_entrenador");

        // Si no existe, inserta/registra un nuevo entrenador y devuelve el id autogenerado
        PreparedStatement insertar = conn.prepareStatement(
                "INSERT INTO entrenador (nombre, region, telefono) VALUES (?,?,?)",
                Statement.RETURN_GENERATED_KEYS);
        insertar.setString(1, p.getNombreEntrenador());
        insertar.setString(2, p.getRegionEntrenador());
        insertar.setString(3, p.getTelefonoEntrenador());
        insertar.executeUpdate();
        ResultSet keys = insertar.getGeneratedKeys();
        keys.next();
        return keys.getInt(1);
    }

    // Inserta un nuevo pokémon en la Base de Datos, primero asegurando que su entrenador exista
    @Override
    public void insertar(Pokemon p) {
        try (Connection conn = ConexionBD.getConnection()) {
            int idEntrenador = obtenerOCrearEntrenador(conn, p);

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO pokemon (codigoIngreso, nombre, tipo, naturaleza, peso, altura, salud_actual, estado, " +
                            "hidratacion, envenenado, dureza, enterrado, transparencia, maldicion, id_entrenador) " +
                            "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");

            // Datos comunes Sacado desde la clase Pokemon que es la clase madre
            ps.setString(1, p.getCodigoIngreso());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getTipoNombre());
            ps.setString(4, p.getNaturaleza());
            ps.setDouble(5, p.getPeso());
            ps.setDouble(6, p.getAltura());
            ps.setInt(7, p.getSaludActual());
            ps.setString(8, p.getEstado());

            // Campos según el tipo de pokemon
            if (p instanceof PokemonAgua a) {
                // PokemonAgua
                ps.setInt(9, a.getNivelHidratacion());
                ps.setBoolean(10, a.isEnvenenado());
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.BOOLEAN);
                ps.setNull(13, Types.INTEGER);
                ps.setNull(14, Types.BOOLEAN);
            } else if (p instanceof PokemonTierra t) {
                // PokemonTierra
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.BOOLEAN);
                ps.setInt(11, t.getDurezaPiel());
                ps.setBoolean(12, t.isEnterrado());
                ps.setNull(13, Types.INTEGER);
                ps.setNull(14, Types.BOOLEAN);
            } else if (p instanceof PokemonFantasma f) {
                // PokemonFantasma
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.BOOLEAN);
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.BOOLEAN);
                ps.setInt(13, f.getNivelTransparencia());
                ps.setBoolean(14, f.isMaldicionActiva());
            }

            // Foreing Key que conecta el pokémon con su entrenador en la Base Datos
            ps.setInt(15, idEntrenador);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Actualiza un pokémon existente en la Base de Datos
    @Override
    public void modificar(Pokemon p) {
        try (Connection conn = ConexionBD.getConnection()) {
            int idEntrenador = obtenerOCrearEntrenador(conn, p);

            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE pokemon SET nombre=?, tipo=?, naturaleza=?, peso=?, altura=?, salud_actual=?, estado=?, " +
                            "hidratacion=?, envenenado=?, dureza=?, enterrado=?, transparencia=?, maldicion=?, id_entrenador=? " +
                            "WHERE codigoIngreso=?");

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTipoNombre());
            ps.setString(3, p.getNaturaleza());
            ps.setDouble(4, p.getPeso());
            ps.setDouble(5, p.getAltura());
            ps.setInt(6, p.getSaludActual());
            ps.setString(7, p.getEstado());

            if (p instanceof PokemonAgua a) {
                ps.setInt(8, a.getNivelHidratacion());
                ps.setBoolean(9, a.isEnvenenado());
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.BOOLEAN);
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.BOOLEAN);
            } else if (p instanceof PokemonTierra t) {
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.BOOLEAN);
                ps.setInt(10, t.getDurezaPiel());
                ps.setBoolean(11, t.isEnterrado());
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.BOOLEAN);
            } else if (p instanceof PokemonFantasma f) {
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.BOOLEAN);
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.BOOLEAN);
                ps.setInt(12, f.getNivelTransparencia());
                ps.setBoolean(13, f.isMaldicionActiva());
            }

            ps.setInt(14, idEntrenador);
            ps.setString(15, p.getCodigoIngreso());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Elimina un pokémon de la Base de Datos por su código de ingreso
    @Override
    public void eliminar(String codigoIngreso) {
        try (Connection conn = ConexionBD.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM pokemon WHERE codigoIngreso=?");
            ps.setString(1, codigoIngreso);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Trae todos los pokémon de la Base de Datos con los datos de su entrenador
    @Override
    public List<Pokemon> listarTodos() {
        List<Pokemon> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "SELECT p.*, e.nombre AS nombre_ent, e.region, e.telefono " +
                            "FROM pokemon p JOIN entrenador e ON p.id_entrenador = e.id_entrenador");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Pokemon pk = crearPokemonDesdeRS(rs);
                lista.add(pk);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    // Busca un pokémon específico registrado en la Base de Datos por su código
    @Override
    public Pokemon buscarPorCodigo(String codigoIngreso) {
        try (Connection conn = ConexionBD.getConnection()) {
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT p.*, e.nombre AS nombre_ent, e.region, e.telefono " +
                            "FROM pokemon p JOIN entrenador e ON p.id_entrenador = e.id_entrenador " +
                            "WHERE p.codigoIngreso=?");
            ps.setString(1, codigoIngreso);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return crearPokemonDesdeRS(rs);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    // Crea la subclase correcta (Agua/Tierra/Fantasma) según la columna "tipo" del ResultSet
    private Pokemon crearPokemonDesdeRS(ResultSet rs) throws SQLException {
        String tipo = rs.getString("tipo");
        String codigo = rs.getString("codigoIngreso");
        String nombre = rs.getString("nombre");
        String naturaleza = rs.getString("naturaleza");
        double peso = rs.getDouble("peso");
        double altura = rs.getDouble("altura");
        int salud = rs.getInt("salud_actual");
        String nombreEnt = rs.getString("nombre_ent");
        String region = rs.getString("region");
        String telefono = rs.getString("telefono");
        String estado = rs.getString("estado");

        // Crea la subclase que corresponda según el tipo guardado en la Base de Datos
        Pokemon pk;
        switch (tipo) {
            case "Agua" -> pk = new PokemonAgua(codigo, nombre, naturaleza, peso, altura, salud,
                    nombreEnt, region, telefono, rs.getInt("hidratacion"), rs.getBoolean("envenenado"));
            case "Tierra" -> pk = new PokemonTierra(codigo, nombre, naturaleza, peso, altura, salud,
                    nombreEnt, region, telefono, rs.getInt("dureza"), rs.getBoolean("enterrado"));
            case "Fantasma" -> pk = new PokemonFantasma(codigo, nombre, naturaleza, peso, altura, salud,
                    nombreEnt, region, telefono, rs.getInt("transparencia"), rs.getBoolean("maldicion"));
            default -> throw new RuntimeException("Tipo desconocido: " + tipo);
        };
        pk.setEstado(estado);
        return pk;
    }
}
