import helpers.ConsoleHelper;
import modelo.Departamento;
import modelo.Empleado;
import org.w3c.dom.ls.LSOutput;
import servicios.Servicio;
import servicios.ServicioImpl;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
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
                servicio.listarDepartamentos().forEach(System.out::println);
                long id = ConsoleHelper.pedirLong("Introduce el ID del departamento:");
                departamento = servicio.listarDepartamentos().stream()
                        .filter(d -> d.getIddepartamento() == id)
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
            servicio.listarDepartamentos().forEach(System.out::println);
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
            servicio.listarEmpleados().forEach(System.out::println);
            long idEmpleado = ConsoleHelper.pedirLong("Introduce el ID del empleado");
            Empleado empleado = servicio.obtenerEmpleado(idEmpleado);
            servicio.listarDepartamentos().forEach(System.out::println);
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
            servicio.listarEmpleados().forEach(System.out::println);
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

            Map<String, Double> sueldoMedio = empleados.stream()
                    .collect(Collectors.groupingBy(
                            e -> e.getDepartamento().getNombre(),
                            Collectors.averagingDouble(Empleado::getSueldo)
                    ));
            // System.out.println(sueldoMedio);
            sueldoMedio.forEach((d, s) -> System.out.printf("%s : %.2f\n", d, s));

        } catch (SQLException e) {
            System.out.println("Error al obtener sueldos: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        boolean salir = false;

        while (!salir) {
            System.out.println("""
                    1. Alta de Departamento
                    2. Alta de Empleado
                    3. Listado de Empleados por Departamento
                    4. Transferencia de empleado
                    5. Baja de empleado
                    6. Listado de sueldos medios por Departamento
                    0. Salir
                    """);
            int selected = ConsoleHelper.pedirEntero("Selecciona una opción: ", 0, 6);

            switch (selected) {
                case 1 -> altaDepartamento();
                case 2 -> altaEmpleado();
                case 3 -> listarEmpleadosPorDept();
                case 4 -> transferEmpleado();
                case 5 -> bajaEmpleado();
                case 6 -> sueldoMedioPorDept();
                case 0 -> salir = true;


            }
        }

    }
}
