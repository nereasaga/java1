package es.ipartek.poo.sobrecarga.ejercicioCuentaBancaria;

public class App {
    public static void main(String[] args) {

        CuentaBancaria obj = new CuentaBancaria("25643254782465246", "Nerea");
        CuentaBancaria obj2 = new CuentaBancaria("762538765276852876", "Pepe", 1000);

        // Depositar
        obj.depositar(500);
        obj2.depositar(100, CuentaBancaria.DOLAR);

        System.out.println("Depositar:");
        System.out.println(obj.getSaldo());
        System.out.println(obj2.getSaldo());

        // Retirar
        obj.retirar(100);
        obj2.retirar(100, CuentaBancaria.PESO);

        System.out.println("Retirar:");
        System.out.println(obj.getSaldo());
        System.out.println(obj2.getSaldo());

        // Mostrar datos
        System.out.println("Mostrar datos:");
        System.out.println(obj.mostrarDatos());
        System.out.println(obj2.mostrarDatos());

    }
}
