package dao;

import modelo.Departamento;
import modelo.Empleado;

import java.sql.Connection;
import java.sql.SQLException;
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
        String sql = "SELECT idempleado, dni, nombre, sueldo, iddepartamento FROM empleados";
        try (Statement st = con.createStatement();) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Empleado empleado = new Empleado();
                empleado.setIdempleado(rs.getLong("idempleado"));
                empleado.setDni(rs.getString("dni"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setSueldo(rs.getFloat("sueldo"));
                Departamento departamento = departamentoDAO.obtener(rs.getLong("iddepartamento"));
                empleados.add(empleado);
            }
        }
        return empleados;
    }

    @Override
    public Empleado obtener(Long id) throws SQLException {
        CrudDAO<Departamento> departamentoDAO = new DepartamentoDAO(con);
        Empleado empleado = null;
        String sql = "SELECT idempleado, dni, nombre, sueldo, iddepartamento FROM empleados WHERE id = ?";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setLong(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                empleado = new Empleado();
                empleado.setIdempleado(rs.getLong("idempleado"));
                empleado.setDni(rs.getString("dni"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setSueldo(rs.getFloat("sueldo"));
                Departamento departamento = departamentoDAO.obtener(rs.getLong("iddepartamento"));
                empleado.setDepartamento(departamento);
            }
        }
        return empleado;
    }

    @Override
    public void insertar(Empleado obj) throws SQLException {
        String sql = "INSERT INTO empleados(dni, nombre, sueldo, iddepartamento) VALUES ( ?, ?, ?, ?)";
        try (PreparedStatement pst = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, obj.getDni());
            pst.setString(2, obj.getNombre());
            pst.setFloat(3, obj.getSueldo());
            pst.setLong(4, obj.getDepartamento().getIddepartamento());
            pst.executeUpdate();

            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) {
                obj.setId(rs.getLong(1));
            }
        }
    }

    @Override
    public void actualizar(Empleado obj) throws SQLException {
        String sql = "UPDATE empleados SET dni = ?, nombre = ?, sueldo = ?, iddepartamento= ? WHERE id = ?";
        try ( PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, obj.getDni());
            pst.setString(2, obj.getNombre());
            pst.setFloat(3, obj.getSueldo());
            pst.setLong(4, obj.getDepartamento().getIddepartamento());
            pst.setLong(5, obj.getId());
            pst.executeUpdate();
        }
    }

    @Override
    public void eliminar(Empleado obj) throws SQLException {
        String sql = "DELETE FROM empleados WHERE id = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setLong(1, obj.getId());
            pst.executeUpdate();
        }
    }
}
