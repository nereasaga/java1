package es.ipartek.ejercicioCuentaBancariaSolucion;

import java.time.LocalDate;

public class App {

    public static void main(String[] args) {

        Cliente objCliente = new Cliente("11223344X", "Jhon", "none@none.com",
                LocalDate.of(1980, 4, 20));

        CuentaBancaria cuenta1 = new CuentaBancaria("1023-4569", objCliente );
        CuentaBancaria cuenta2 = new CuentaBancaria("3945-3937", objCliente, 1200.0f);

        System.out.println("Ingreso de 1200€");
        cuenta1.depositar(1200.0f);
        System.out.println(cuenta1.obtenerDatos());

        System.out.println("Ingreso de 500$");
        cuenta1.depositar( 500.0f, CuentaBancaria.DOLAR);
        System.out.println(cuenta1.obtenerDatos());

        System.out.println("Retirada de 200 pesos");
        cuenta1.retirar(200, CuentaBancaria.PESO);
        System.out.println(cuenta1.obtenerDatos());

        System.out.println("Transferencia 500€ entre cuentas con comision de 20€");
        cuenta1.transferir(cuenta2, 500.0f, 20.0f);
        System.out.println(cuenta1.obtenerDatos());
        System.out.println(cuenta2.obtenerDatos());

    }

}
