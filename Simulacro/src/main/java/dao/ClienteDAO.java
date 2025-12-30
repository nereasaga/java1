package dao;

import modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements CrudDAO<Cliente>{

    private Connection con;

    public ClienteDAO(Connection connection) {
        con = connection;
    }

    @Override
    public List<Cliente> listar() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT id, dni, nombre FROM clientes";
        try (Statement st = con.createStatement();) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setId(rs.getLong("id"));
                cliente.setDni(rs.getString("dni"));
                cliente.setNombre(rs.getString("nombre"));
                clientes.add(cliente);
            }
        }
        return clientes;
    }

    @Override
    public Cliente obtener(Long id) throws SQLException {
        Cliente cliente = null;
        String sql = "SELECT id, dni, nombre FROM clientes WHERE id = ?";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setLong(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                cliente = new Cliente();
                cliente.setId(rs.getLong("id"));
                cliente.setDni(rs.getString("dni"));
                cliente.setNombre(rs.getString("nombre"));
            }
        }
        return cliente;
    }

    @Override
    public void insertar(Cliente obj) throws SQLException {
        String sql = "INSERT INTO clientes( dni, nombre ) VALUES (?, ?)";
        try ( PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, obj.getDni());
            pst.setString(2, obj.getNombre());
            pst.executeUpdate();
            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) obj.setId(rs.getLong(1));
        }
    }

    @Override
    public void actualizar(Cliente obj) throws SQLException {
        throw new SQLException("Método no implementado");
    }

    @Override
    public void eliminar(Cliente obj) throws SQLException {
        throw new SQLException("Método no implementado");
    }
}
