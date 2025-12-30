package dao;

import modelo.Departamento;
import modelo.Empleado;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO implements CrudDAO<Empleado> {

    private Connection con;

    public EmpleadoDAO(Connection connection) {
        con = connection;
    }

    @Override
    public List<Empleado> listar() throws SQLException {
        CrudDAO<Departamento> departamentoDAO = new DepartamentoDAO(con);
        List<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT id, dni, nombre, sueldo, id_departamento FROM empleados";
        try (Statement st = con.createStatement();) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Empleado empleado = new Empleado();
                empleado.setIdempleado(rs.getLong("id"));
                empleado.setDni(rs.getString("dni"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setSueldo(rs.getFloat("sueldo"));
                Departamento departamento = departamentoDAO.obtener(rs.getLong("id_departamento"));
                empleado.setDepartamento(departamento);
                empleados.add(empleado);
            }
        }
        return empleados;
    }

    @Override
    public Empleado obtener(Long id) throws SQLException {
        CrudDAO<Departamento> departamentoDAO = new DepartamentoDAO(con);
        Empleado empleado = null;
        String sql = "SELECT id, dni, nombre, sueldo, id_departamento FROM empleados WHERE id = ?";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setLong(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                empleado = new Empleado();
                empleado.setIdempleado(rs.getLong("id"));
                empleado.setDni(rs.getString("dni"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setSueldo(rs.getFloat("sueldo"));
                Departamento departamento = departamentoDAO.obtener(rs.getLong("id"));
                empleado.setDepartamento(departamento);
            }
        }
        return empleado;
    }

    @Override
    public void insertar(Empleado obj) throws SQLException {
        String sql = "INSERT INTO empleados(dni, nombre, sueldo, id_departamento) VALUES ( ?, ?, ?, ?)";
        try (PreparedStatement pst = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, obj.getDni());
            pst.setString(2, obj.getNombre());
            pst.setFloat(3, obj.getSueldo());
            pst.setLong(4, obj.getDepartamento().getIddepartamento());
            pst.executeUpdate();

            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) {
                obj.setIdempleado(rs.getLong(1));
            }
        }
    }

    @Override
    public void actualizar(Empleado obj) throws SQLException {
        String sql = "UPDATE empleados SET dni = ?, nombre = ?, sueldo = ?, id_departamento= ? WHERE id = ?";
        try ( PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, obj.getDni());
            pst.setString(2, obj.getNombre());
            pst.setFloat(3, obj.getSueldo());
            pst.setLong(4, obj.getDepartamento().getIddepartamento());
            pst.setLong(5, obj.getIdempleado());
            pst.executeUpdate();
        }
    }

    @Override
    public void eliminar(Empleado obj) throws SQLException {
        String sql = "DELETE FROM empleados WHERE id = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setLong(1, obj.getIdempleado());
            pst.executeUpdate();
        }
    }
}
