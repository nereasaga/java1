package dao;

import modelo.Batalla;
import modelo.Clase;
import modelo.Personaje;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BatallaDAO implements CrudDAO<Batalla>{

    private Connection con;

    public BatallaDAO(Connection connection) {
        con = connection;
    }

    @Override
    public List<Batalla> listar() throws SQLException {
        CrudDAO<Personaje> personajeDAO = new PersonajeDAO(con);
        List<Batalla> batallas = new ArrayList<>();
        String sql = "SELECT id, id_atacante, id_defensor, id_vencedor, fecha, resumen FROM batallas";
        try (Statement st = con.createStatement();) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Batalla batalla = new Batalla();
                batalla.setId(rs.getLong("id"));
                Personaje atacante = personajeDAO.obtener(rs.getLong("id_atacante"));
                Personaje defensor = personajeDAO.obtener(rs.getLong("id_defensor"));
                Personaje vencedor = personajeDAO.obtener(rs.getLong("id_vencedor"));
                batalla.setAtacante(atacante);
                batalla.setDefensor(defensor);
                batalla.setVencedor(vencedor);
                batalla.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                batalla.setResumen(rs.getString("resumen"));
                batallas.add(batalla);
            }
        }
        return batallas;
    }

    @Override
    public Batalla obtener(Long id) throws SQLException {
        CrudDAO<Personaje> personajeDAO = new PersonajeDAO(con);
        Batalla batalla = null;
        String sql = "SELECT id, id_atacante, id_defensor, id_vencedor, fecha, resumen FROM batallas WHERE id = ?";
        try (PreparedStatement pst = con.prepareStatement(sql);) {
            pst.setLong(1, id);
            ResultSet rs = pst.executeQuery(sql);
            while (rs.next()) {
                batalla = new Batalla();
                batalla.setId(rs.getLong("id"));
                Personaje atacante = personajeDAO.obtener(rs.getLong("id_atacante"));
                Personaje defensor = personajeDAO.obtener(rs.getLong("id_defensor"));
                Personaje vencedor = personajeDAO.obtener(rs.getLong("id_vencedor"));
                batalla.setAtacante(atacante);
                batalla.setDefensor(defensor);
                batalla.setVencedor(vencedor);
                batalla.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                batalla.setResumen(rs.getString("resumen"));
            }
        }
        return batalla;
    }

    @Override
    public void insertar(Batalla elemento) throws SQLException {
        String sql = "INSERT INTO batallas(id_atacante, id_defensor, id_vencedor, fecha, resumen) VALUES ( ?, ?, ?, ?, ?)";
        try (PreparedStatement pst = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            pst.setLong(1, elemento.getAtacante().getId());
            pst.setLong(2, elemento.getDefensor().getId());
            pst.setLong(3, elemento.getVencedor().getId());
            pst.setTimestamp(4, Timestamp.valueOf(elemento.getFecha()));
            pst.setString(5, elemento.getResumen());
            pst.executeUpdate();

            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) {
                elemento.setId(rs.getLong(1));
            }
        }
    }

    @Override
    public void actualizar(Batalla elemento) throws SQLException {
        throw new SQLException("Operación no implementada.");
    }

    @Override
    public void eliminar(Batalla elemento) throws SQLException {
        throw new SQLException("Operación no implementada.");
    }
}
