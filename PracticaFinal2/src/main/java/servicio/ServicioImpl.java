package servicio;

import dao.CrudDAO;
import datasource.Database;
import modelo.Departamento;
import modelo.Empleado;

public class ServicioImpl implements Servicio {
    @Override
    public void altaDepartamento(Departamento departamento) throws SQLException {
        try (Connection con = Database.getConnection()) {
            CrudDAO<Departamento> departamentoDAO = new DepartamentoDAO(con);
            departamentoDAO.insertar(departamento);
        }
    }

    @Override
    public void altaEmpleado(Empleado empleaado) throws SQLException {
        try (Connection con = Database.getConnection()) {
            CrudDAO<Empleado> empleadoDAO = new EmpleadoDAO(con);
            empleadoDAO.insertar(empleado);
        }
    }

    @Override
    public List<Departamento> listarDepartamentos() throws SQLException {
        List<Departamento> departamentos = new ArrayList<>();
        try(Connection con = Database.getConnection()) {
            CrudDAO<Departamento> departamentoDAO = new DepartamentoDAO(con);
            departamentos = departamentoDAO.listar();
        }
        return departamentos;
    }

    @Override
    public List<Empleado> listarEmpleados() throws SQLException {
        List<Empleado> empleados = new ArrayList<>();
        try(Connection con = Database.getConnection()) {
            CrudDAO<Empleado> empleadoDAO = new empleadoDAO(con);
            empleados = empleadoDAO.listar();
        }
        return empleados;
    }

    @Override
    public Departamento obtenerDepartamento(long id) throws SQLException {
        try (Connection con = Database.getConnection()) {
            CrudDAO<Departamento> departamentoDAO = new DepartamentoDAO(con);
            Departamento departamento = departamentoDAO.obtener(id);
        }
        return departamento;
    }

    @Override
    public Empleado obtenerEmpleado(long id) throws SQLException {
        try (Connection con = Database.getConnection()) {
            CrudDAO<Empleado> empleadoDAO = new EmpleadoDAO(con);
            Empleado empleado = empleadoDAO.obtener(id);
        }
        return empleado;
    }

    @Override
    public void actualizarEmpleado(Empleado empleado) throws SQLException {
        try (Connection con = Database.getConnection()) {
            CrudDAO<Empleado> empleadoDAO = new EmpleadoDAO(con);
            empleadoDAO.actualizar(empleado);
        }
    }

    @Override
    public void bajaEmpleado(Empleado empleado) throws SQLException {
        try (Connection con = Database.getConnection()) {
            CrudDAO<Empleado> empleadoDAO = new EmpleadoDAO(con);
            empleadoDAO.eliminar(empleado);
        }
    }
}
