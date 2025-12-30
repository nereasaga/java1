package dao;

import modelo.Clase;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ClaseDAO implements CrudDAO<Clase>{

    private Connection con;

    public ClaseDAO(Connection connection) {
        con = connection;
    }

    @Override
    public List<Clase> listar() throws SQLException {
        List<Clase> clases = new ArrayList<>();
        String sql = "SELECT id, nombre, bonif_nivel, bonif_exp, bonif_vida, bonif_aleatorio FROM clases";
        try (Statement st = con.createStatement();) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Clase clase = new Clase();
                clase.setId(rs.getLong("id"));
                clase.setNombre(rs.getString("nombre"));
                clase.setBonificacionNivel(rs.getFloat("bonif_nivel"));
                clase.setBonificacionExp(rs.getFloat("bonif_exp"));
                clase.setBonificacionVida(rs.getFloat("bonif_vida"));
                clase.setBonificacionAzar(rs.getInt("bonif_exp"));
                clases.add(clase);
            }
        }
        return clases;
    }

    @Override
    public Clase obtener(Long id) throws SQLException {
        Clase clase = null;
        String sql = "SELECT id, nombre, bonif_nivel, bonif_exp, bonif_vida, bonif_aleatorio FROM clases WHERE id = ?";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setLong(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                clase = new Clase();
                clase.setId(rs.getLong("id"));
                clase.setNombre(rs.getString("nombre"));
                clase.setBonificacionNivel(rs.getFloat("bonif_nivel"));
                clase.setBonificacionExp(rs.getFloat("bonif_exp"));
                clase.setBonificacionVida(rs.getFloat("bonif_vida"));
                clase.setBonificacionAzar(rs.getInt("bonif_exp"));
            }
        }
        return clase;
    }

    @Override
    public void insertar(Clase elemento) throws SQLException {
        String sql = "INSERT INTO clases( nombre, bonif_nivel, bonif_exp, bonif_vida, bonif_aleatorio ) VALUES (?, ?, ?, ?, ?)";
        try ( PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, elemento.getNombre());
            pst.setFloat(2, elemento.getBonificacionNivel());
            pst.setFloat(3, elemento.getBonificacionExp());
            pst.setFloat(4, elemento.getBonificacionVida());
            pst.setInt(5, elemento.getBonificacionAzar());
            pst.executeUpdate();
            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) elemento.setId(rs.getLong(1));
        }
    }

    @Override
    public void actualizar(Clase elemento) throws SQLException {
        throw new SQLException("Operación no implementada.");
    }

    @Override
    public void eliminar(Clase elemento) throws SQLException {
        throw new SQLException("Operación no implementada.");
    }
}
