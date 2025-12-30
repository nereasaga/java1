package v1;

import modelo.Cliente;
import modelo.Cuenta;
import servicio.Servicio;
import servicio.ServicioImpl;

import java.sql.SQLException;

public class App {

    public static void altaCliente() {
        try {
            Servicio servicio = new ServicioImpl();
            String dni = ConsoleHelper.pedirCadena("DNI del cliente:");
            String nombre = ConsoleHelper.pedirCadena("Nombre del cliente:");
            Cliente cliente = new Cliente(dni, nombre);
            servicio.altaCliente(cliente);
            System.out.println("Cliente dado de alta");
        } catch (SQLException e) {
            System.out.println("Error creando cliente: " + e.getMessage());
        }
    }

    public static void altaCuenta() {
        try {
            Cliente cliente = null;
            Servicio servicio = new ServicioImpl();
            do {
                System.out.println(servicio.listarClientes());
                String dni = ConsoleHelper.pedirCadena("Introduce el DNI del cliente:");
                cliente = servicio.listarClientes().stream()
                        .filter(c -> c.getDni().equalsIgnoreCase(dni))
                        .findFirst()
                        .orElse(null);
                if (cliente == null) System.out.println("Introduce un DNI existente.");
            } while (cliente == null);

            String iban = ConsoleHelper.pedirCadena("Introduce el IBAN de la nueva cuenta: ");
            Cuenta cuenta = new Cuenta(iban, cliente);
            servicio.altaCuenta(cuenta);
            System.out.println("Cuenta registrada.");

        } catch (SQLException e) {
            System.out.println("Error creando cuenta: " + e.getMessage());
        }
    }

    public static void listarCuentas() {
        Servicio servicio = new ServicioImpl();
        try {
            System.out.println(servicio.listarCuentas());

        } catch (SQLException e) {
            System.out.println("No se han podido obtener las cuentas. " + e.getMessage());
        }
    }

    public static Cuenta pedirCuenta(String mensaje) throws SQLException {
        Servicio servicio = new ServicioImpl();
        Cuenta cuenta = null;
        String iban = ConsoleHelper.pedirCadena(mensaje);
        try {
            cuenta = servicio.listarCuentas().stream()
                    .filter(c -> c.getIban().equalsIgnoreCase(iban))
                    .findFirst()
                    .orElse(null);
        } catch (SQLException e) {
            System.out.println("Error al obtener la cuenta: " + e.getMessage());
        }
        if (cuenta == null) {
            System.out.println("Introduce un IBAN existente.");
        }
        return cuenta;
    }

    public static void ingresarRetirar() {
        Servicio servicio = new ServicioImpl();
        Cuenta cuenta = null;
        try {
            do {
                listarCuentas();
                cuenta = pedirCuenta("Introduce el IBAN de la cuenta: ");
            } while (cuenta == null);

            int opcion = ConsoleHelper.pedirEntero("1.- INGRESO / 0.- RETIRADA: ", 0, 1);

            if (opcion == 0) {
                float cantidad = ConsoleHelper.pedirFloat("Introduzca cantidad a retirar: ", 0);
                if (cuenta.getSaldo()>= cantidad) {
                    cuenta.setSaldo((cuenta.getSaldo()-cantidad));
                    servicio.actualizarCuenta(cuenta);
                    System.out.println("Cuenta actualizada.");
                    System.out.println(cuenta);
                } else {
                    System.out.println("No hay suficiente saldo.");
                }

            } else if (opcion == 1) {
                float cantidad = ConsoleHelper.pedirFloat("Introduzca cantidad a ingresar: ", 0);
                cuenta.setSaldo((cuenta.getSaldo()+cantidad));
                servicio.actualizarCuenta(cuenta);
                System.out.println("Cuenta actualizada.");
                System.out.println(cuenta);
            }

        } catch (SQLException e) {
            System.out.println("Error en la operación. " + e.getMessage());
        }
    }

    public static void transferir() {
        Servicio servicio = new ServicioImpl();
        Cuenta cuentaO = null;
        Cuenta cuentaD = null;

        try {
            listarCuentas();
            do {
                cuentaO = pedirCuenta("Introduce el IBAN de la cuenta origen: ");
            } while (cuentaO == null);
            do {
                cuentaD = pedirCuenta("Introduce el IBAN de la cuenta destino: ");
            } while (cuentaD == null);

            float cantidad = ConsoleHelper.pedirFloat("Introduce la cantidad", 0);
            if (cuentaO.getSaldo()>= cantidad) {
                servicio.transferencia(cuentaO, cuentaD, cantidad);
                System.out.println("Transferencia completada.");
                System.out.println("Cuenta origen: ");
                System.out.println(cuentaO);
                System.out.println("Cuenta destino: ");
                System.out.println(cuentaD);
            } else {
                System.out.println("No hay suficiente saldo.");
            }


        } catch (SQLException e) {
            System.out.println("Error en la transacción. " + e.getMessage());
        }
    }

    public static void saldoMedio() {
        Servicio servicio = new ServicioImpl();
        System.out.println("SALDO MEDIO POR CLIENTE: ");
        try {
            System.out.println(servicio.saldoMedioCliente());
        } catch (SQLException e) {
            System.out.println("No se ha podido cargar la lista. " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        boolean salir = false;
        while (!salir) {
            System.out.println("""
                    1.- ALTA CLIENTE
                    2.- ALTA CUENTA
                    3.- LISTAR CUENTAS
                    4.- OPERACION CUENTAS
                    5.- TRANSFERENCIA
                    6.- MEDIA SALDO POR CLIENTE
                    0.- SALIR
                    """);
            int selected = ConsoleHelper.pedirEntero("Selecciona una opción: ");

            switch (selected) {
                case 1 -> altaCliente();
                case 2 -> altaCuenta();
                case 3 -> listarCuentas();
                case 4 -> ingresarRetirar();
                case 5 -> transferir();
                case 6 -> saldoMedio();
                case 0 -> salir = true;


            }
        }



    }
}
