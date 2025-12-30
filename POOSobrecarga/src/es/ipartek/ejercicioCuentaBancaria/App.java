package es.ipartek.ejercicioCuentaBancaria;

public class App {
    public static void main(String[] args) {

        // Instanciamos objeto CuentaBancaria


        //CuentaBancaria cuenta = new CuentaBancaria("1234-4566", "Jhonny", 120.0f);
        CuentaBancaria cuenta = new CuentaBancaria("1234-5677", "Jhonny");
        System.out.printf("El saldo inicial es %.2f\n", cuenta.getSaldo());

        // Ingresar 60€
        cuenta.depositar( 60.0f );
        System.out.printf("El saldo tras ingresar 60€  es %.2f\n", cuenta.getSaldo());
        // Ingresar 30$
        cuenta.depositar( 30.0f, CuentaBancaria.DOLAR);
        System.out.printf("El saldo tras ingresar 30 dolares es %.2f\n", cuenta.getSaldo());
        // retirar 10Libras
        cuenta.retirar(10.0f, CuentaBancaria.LIBRA);
        // Obtenemos saldo resultante
        System.out.printf("El saldo final es %.2f\n", cuenta.getSaldo());
        // Visualizamos datos de la cuenta
        cuenta.mostrarDatos();
    }
}
