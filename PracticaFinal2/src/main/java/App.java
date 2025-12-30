import helpers.ConsoleHelper;
import modelo.Departamento;
import modelo.Empleado;
import servicio.Servicio;
import servicio.ServicioImpl;

import java.util.List;
import java.util.stream.Collectors;

public class App {

    public static void altaDepartamento() {
        try {
            Servicio servicio = new ServicioImpl();
            String nombre = ConsoleHelper.pedirCadena("Nombre del nuevo departamento:");
            Departamento departamento = new Departamento(nombre);
            servicio.altaDepartamento(departamento);
            System.out.println("Departamento dado de alta");
        } catch (SQLException e) {
            System.out.println("Error creando departamento: " + e.getMessage());
        }
    }

    public static void altaEmpleado() {
        Departamento departamento = null;
        Servicio servicio = new ServicioImpl();

        String dni = ConsoleHelper.pedirCadena("Introduce el DNI del nuevo empleado: ");
        String nombre = ConsoleHelper.pedirCadena("Introduce el nombre: ");
        float sueldo = ConsoleHelper.pedirFloat("Introduce el sueldo:");

        try {
            do {
                System.out.println(servicio.listarDepartamentos());
                long id = ConsoleHelper.pedirLong("Introduce el ID del departamento:");
                departamento = servicio.listarDepartamentos().stream()
                        .filter(d -> d.getIddepartamento == id)
                        .findFirst()
                        .orElse(null);
                if (departamento == null) System.out.println("Introduce un ID existente.");
            } while (departamento == null);

            Empleado empleado = new Empleado(dni, nombre, sueldo, departamento);
            servicio.altaEmpleado(empleado);
            System.out.println("Empleado registrado.");

        } catch (SQLException e) {
            System.out.println("Error creando empleado: " + e.getMessage());
        }
    }

    public static void listarEmpleadosPorDept() {
        Servicio servicio = new ServicioImpl();
        try {
            servicio.listarDepartamentos();
            long idDept = ConsoleHelper.pedirLong("Introduce el ID del departamento: ");
            List<Empleado> empleados = servicio.listarEmpleados();
            List<Empleado> empleadosPorDept = empleados.stream()
                    .filter(e -> e.getDepartamento().getIddepartamento() == idDept)
                    .toList();

            empleadosPorDept.forEach(System.out::println);

        }catch (SQLException e) {
            System.out.println("Error al obtener empleados: " + e.getMessage());
        }
    }

    public static void transferEmpleado() {
        Servicio servicio = new ServicioImpl();

        try {
            servicio.listarEmpleados();
            long idEmpleado = ConsoleHelper.pedirLong("Introduce el ID del empleado");
            Empleado empleado = servicio.obtenerEmpleado(idEmpleado);
            servicio.listarDepartamentos();
            long idDept = ConsoleHelper.pedirLong("Selecciona el ID del departamento al que se va a transferir el empleado: ");
            Departamento departamento = servicio.obtenerDepartamento(idDept);
            empleado.setDepartamento(departamento);
            servicio.actualizarEmpleado(empleado);
            System.out.println("Empleado actualizado.");


        } catch (SQLException e) {
            System.out.println("Error al transferir empleado: " + e.getMessage());
        }
    }

    public static void bajaEmpleado() {
        Servicio servicio = new ServicioImpl();
        try {
            servicio.listarEmpleados();
            long idEmpleado = ConsoleHelper.pedirLong("Introduce el ID del empleado");
            Empleado empleado = servicio.obtenerEmpleado(idEmpleado);
            servicio.bajaEmpleado(empleado);
            System.out.println("Empleado eliminado.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar empleado: " + e.getMessage());
        }
    }

    public static void sueldoMedioPorDept() {
        Servicio servicio = new ServicioImpl();
        try{
            List<Empleado> empleados = servicio.listarEmpleados();

            Map<Departamento, Float> sueldoMedio = empleados.stream()
                    .collect(Collectors.groupingBy(
                            Empleado::getDepartamento,
                            Collectors.averagingDouble(Empleado::getSueldo)
                    ));
            System.out.println(sueldoMedio);

        } catch (SQLException e) {
            System.out.println("Error al obtener sueldos: " + e.getMessage());
        }
    }


    public static void main(String[] args) {

    }
}
