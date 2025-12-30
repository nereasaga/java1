package es.ipartek.poo.asociaciones.ejercicioCuentaBancariaAsoc;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {

        Cliente objCliente = new Cliente("Pepe", "hola@hola.com", "1234567X",
                LocalDate.of(1992, 06, 22));

        CuentaBancaria cta1 = new CuentaBancaria("678328762876", objCliente, 20);
        CuentaBancaria cta2 = new CuentaBancaria("852285287", objCliente, 00);

        System.out.println("Cta 1");
        System.out.println(cta1.mostrarDatos());
        System.out.println("Cta 2");
        System.out.println(cta2.mostrarDatos());

        cta1.transferir(cta2, 10);
        System.out.println("Transferir 10€ de cta1 a cta2");
        System.out.println("Cta 1");
        System.out.println(cta1.mostrarDatos());
        System.out.println("Cta 2");
        System.out.println(cta2.mostrarDatos());

        cta2.transferir(cta1, 10, 2);
        System.out.println("Transferir 10€ de cta2 a cta1 y 2€ de comisión");
        System.out.println("Cta 1");
        System.out.println(cta1.mostrarDatos());
        System.out.println("Cta 2");
        System.out.println(cta2.mostrarDatos());

    }
}
