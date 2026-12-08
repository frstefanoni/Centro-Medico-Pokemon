package com.ejemplo.centromedicopokemon.Dao;

import com.ejemplo.centromedicopokemon.Clases.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Implementación concreta del DAO: ejecuta las queries SQL contra la BD pokecenter
public class PokemonDAOImpl implements PokemonDAO {

    // Busca un entrenador en la BD por sus datos; si no existe, lo crea y devuelve su id
    private int obtenerOCrearEntrenador(Connection conn, Pokemon p) throws SQLException {
        // Busca en tabla entrenador por nombre + region + telefono
        PreparedStatement buscar = conn.prepareStatement(
                "SELECT id_entrenador FROM entrenador WHERE nombre=? AND region=? AND telefono=?");
        buscar.setString(1, p.getNombreEntrenador());
        buscar.setString(2, p.getRegionEntrenador());
        buscar.setString(3, p.getTelefonoEntrenador());
        ResultSet rs = buscar.executeQuery();
        if (rs.next()) return rs.getInt("id_entrenador");

        // Si no existe, inserta nuevo entrenador y devuelve el id autogenerado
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

    // Inserta un nuevo pokémon en la BD, primero asegurando que su entrenador exista
    @Override
    public void insertar(Pokemon p) {
        try (Connection conn = ConexionBD.getConnection()) {
            // Primero obtiene o crea el entrenador (tabla madre)
            int idEntrenador = obtenerOCrearEntrenador(conn, p);

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO pokemon (codigoIngreso, nombre, tipo, naturaleza, peso, altura, salud_actual, estado, " +
                            "hidratacion, envenenado, dureza, enterrado, transparencia, maldicion, id_entrenador) " +
                            "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");

            // Datos comunes desde la clase Pokemon
            ps.setString(1, p.getCodigoIngreso());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getTipoNombre());       // Viene del método abstracto de cada subclase
            ps.setString(4, p.getNaturaleza());
            ps.setDouble(5, p.getPeso());
            ps.setDouble(6, p.getAltura());
            ps.setInt(7, p.getSaludActual());
            ps.setString(8, p.getEstado());

            // Campos según tipo — solo se llenan los del tipo correcto, el resto queda null
            if (p instanceof PokemonAgua a) {
                ps.setInt(9, a.getNivelHidratacion());      // Desde PokemonAgua
                ps.setBoolean(10, a.isEnvenenado());   // Desde PokemonAgua
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.BOOLEAN);
                ps.setNull(13, Types.INTEGER);
                ps.setNull(14, Types.BOOLEAN);
            } else if (p instanceof PokemonTierra t) {
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.BOOLEAN);
                ps.setInt(11, t.getDureza());          // Desde PokemonTierra
                ps.setBoolean(12, t.isEnterrado());    // Desde PokemonTierra
                ps.setNull(13, Types.INTEGER);
                ps.setNull(14, Types.BOOLEAN);
            } else if (p instanceof PokemonFantasma f) {
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.BOOLEAN);
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.BOOLEAN);
                ps.setInt(13, f.getTransparencia());   // Desde PokemonFantasma
                ps.setBoolean(14, f.isMaldicion());    // Desde PokemonFantasma
            }

            // FK que conecta el pokémon con su entrenador en la BD
            ps.setInt(15, idEntrenador);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Actualiza un pokémon existente en la BD (mismo patrón de instanceof que insertar)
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

            // Mismo bloque instanceof que en insertar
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
                ps.setInt(10, t.getDureza());
                ps.setBoolean(11, t.isEnterrado());
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.BOOLEAN);
            } else if (p instanceof PokemonFantasma f) {
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.BOOLEAN);
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.BOOLEAN);
                ps.setInt(12, f.getTransparencia());
                ps.setBoolean(13, f.isMaldicion());
            }

            ps.setInt(14, idEntrenador);
            ps.setString(15, p.getCodigoIngreso());    // WHERE — busca por código
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Elimina un pokémon de la BD por su código de ingreso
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

    // Trae todos los pokémon de la BD con los datos de su entrenador (JOIN)
    @Override
    public List<Pokemon> listarTodos() {
        List<Pokemon> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.getConnection()) {
            // JOIN entre pokemon y entrenador para traer todo junto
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

    // Busca un pokémon específico en la BD por su código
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
        String nombreEnt = rs.getString("nombre_ent");  // Viene del JOIN con entrenador
        String region = rs.getString("region");          // Viene del JOIN con entrenador
        String telefono = rs.getString("telefono");      // Viene del JOIN con entrenador
        String estado = rs.getString("estado");

        // Polimorfismo: crea la subclase que corresponda según el tipo guardado en la BD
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