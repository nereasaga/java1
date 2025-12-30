package dao;

import modelo.Clase;
import modelo.Personaje;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonajeDAO implements CrudDAO<Personaje>{

    private Connection con;

    public PersonajeDAO(Connection connection) {
        con = connection;
    }

    @Override
    public List<Personaje> listar() throws SQLException {
        CrudDAO<Clase> claseDAO = new ClaseDAO(con);
        List<Personaje> personajes = new ArrayList<>();
        String sql = "SELECT id, nombre, id_clase, nivel, experiencia, vida FROM personajes WHERE vida > 0";
        try (Statement st = con.createStatement();) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Personaje personaje = new Personaje();
                personaje.setId(rs.getLong("id"));
                personaje.setNombre(rs.getString("nombre"));
                Clase clase = claseDAO.obtener(rs.getLong("id_clase"));
                personaje.setClase(clase);
                personaje.setNivel(rs.getInt("nivel"));
                personaje.setVida(rs.getInt("vida"));
                personaje.setExperiencia(rs.getInt("experiencia"));
                personajes.add(personaje);
            }
        }
        return personajes;
    }

    @Override
    public Personaje obtener(Long id) throws SQLException {
        Personaje personaje = null;
        CrudDAO<Clase> claseDAO = new ClaseDAO(con);
        String sql = "SELECT id, nombre, id_clase, nivel, experiencia, vida FROM personajes WHERE id = ?";
        try(PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setLong(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                personaje = new Personaje();
                personaje.setId(rs.getLong("id"));
                personaje.setNombre(rs.getString("nombre"));
                Clase clase = claseDAO.obtener(rs.getLong("id_clase"));
                personaje.setClase(clase);
                personaje.setNivel(rs.getInt("nivel"));
                personaje.setVida(rs.getInt("vida"));
                personaje.setExperiencia(rs.getInt("experiencia"));
            }
        }
        return personaje;
    }

    @Override
    public void insertar(Personaje elemento) throws SQLException {
        String sql = "INSERT INTO personajes(nombre, id_clase, nivel, experiencia, vida) VALUES ( ?, ?, ?, ?, ?)";
        try (PreparedStatement pst = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, elemento.getNombre());
            pst.setLong(2, elemento.getClase().getId());
            pst.setInt(3, elemento.getNivel());
            pst.setInt(4, elemento.getExperiencia());
            pst.setInt(5, elemento.getVida());
            pst.executeUpdate();

            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) {
                elemento.setId(rs.getLong(1));
            }
        }
    }

    @Override
    public void actualizar(Personaje elemento) throws SQLException {
        String sql = "UPDATE personajes SET nombre = ?, id_clase = ?, nivel = ?, experiencia = ?, vida = ? WHERE id = ?";
        try ( PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, elemento.getNombre());
            pst.setLong(2, elemento.getClase().getId());
            pst.setInt(3, elemento.getNivel());
            pst.setInt(4, elemento.getExperiencia());
            pst.setInt(5, elemento.getVida());
            pst.setLong(6, elemento.getId());
            pst.executeUpdate();
        }
    }

    @Override
    public void eliminar(Personaje elemento) throws SQLException {
        throw new SQLException("Operación no implementada.");
    }
}
