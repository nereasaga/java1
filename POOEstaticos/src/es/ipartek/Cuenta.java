package es.ipartek;

public class Cuenta {

    private static int numCuentas = 0;
    private static float saldoTotal;

    public static float getSaldoTotal() {
        return saldoTotal;
    }

//    {
//        numCuentas = 0;         // Constructor estático
//    }
    public static int getCuentasCreadas() {
        return numCuentas;
    }

    private String nombre;
    private float saldo;

    public Cuenta(String nombre, float saldo) {
        this.nombre = nombre;
        this.saldo = saldo;
        numCuentas++;
        saldoTotal += saldo;
    }

    public void cerrarCuenta() {
        numCuentas--;
        saldoTotal -= this.saldo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public float getSaldo() {
        return saldo;
    }

    public void ingresar(float cantidad) {
        saldo += cantidad;
        saldoTotal += cantidad;
    }

    public void retirar(float cantidad) {
        saldo -= cantidad;
        saldoTotal -= cantidad;
    }

}
