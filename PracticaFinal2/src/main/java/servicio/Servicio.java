package servicio;

public interface Servicio {

    void altaDepartamento(Departamento departamento ) throws SQLException;
    void altaEmpleado( Empleado empleaado ) throws SQLException;
    List<Departamento> listarDepartamentos() throws SQLException;
    List<Empleado> listarEmpleados() throws SQLException;
    Departamento obtenerDepartamento( long id ) throws SQLException;
    Empleado obtenerEmpleado( long id ) throws SQLException;
    void actualizarEmpleado( Empleado empleado ) throws SQLException;
    void bajaEmpleado( Empleado empleado ) throws SQLException;

}
