package dao;

import modelo.Departamento;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DepartamentoDAO implements CrudDAO<Departamento> {

    private Connection con;

    public DepartamentoDAO(Connection connection) {
        con = connection;
    }

    @Override
    public List<Departamento> listar() throws SQLException {
        List<Departamento> departamentos = new ArrayList<>();
        String sql = "SELECT iddepartamento, nombre FROM departamentos";
        try (Statement st = con.createStatement();) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Departamento departamento = new Departamento();
                departamento.setIddepartamento(rs.getLong("iddepartamento"));
                departamento.setNombre(rs.getString("nombre"));
                departamentos.add(departamento);
            }
        }
        return departamentos;
    }

    @Override
    public Departamento obtener(Long id) throws SQLException {
        Departamento departamento = null;
        String sql = "SELECT iddepartamento, nombre FROM departamentos WHERE id = ?";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setLong(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                departamento = new Departamento();
                departamento.setIddepartamento(rs.getLong("id"));
                departamento.setNombre(rs.getString("nombre"));
            }
        }
        return departamento;
    }

    @Override
    public void insertar(Departamento obj) throws SQLException {
        String sql = "INSERT INTO departamentos( iddepartamento, nombre ) VALUES (?, ?)";
        try ( PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, obj.getNombre());
            pst.executeUpdate();
            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) obj.setIddepartamento(rs.getLong(1));
        }
    }

    @Override
    public void actualizar(Departamento obj) throws SQLException {
        throw new SQLException("Método no implementado");
    }

    @Override
    public void eliminar(Departamento obj) throws SQLException {
        throw new SQLException("Método no implementado");
    }
}
