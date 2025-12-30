package es.ipartek.ejercicioCuentaBancaria;

public class CuentaBancaria {

    // Constantes
    public static final float DOLAR = 0.85f;
    public static final float PESO = 0.046f;
    public static final float LIBRA = 1.14f;

    // Atributos
    private String numCuenta;
    private String titular;
    private float saldo;

    // Constructor
    public CuentaBancaria( String numCuenta, String titular ) {
        this.numCuenta = numCuenta;
        this.titular = titular;
        this.saldo = 0.0f;
    }
    public CuentaBancaria( String numCuenta, String titular, float saldo ) {
        this( numCuenta, titular);
        this.saldo = saldo;
    }

    // Propiedades get/set
    public String getNumCuenta() {
        return numCuenta;
    }
    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public float getSaldo() {
        return saldo;
    }

    // Metodos
    // Deposita dinero en euros
    public void depositar( float cantidad ) {
        this.saldo = this.saldo + cantidad;
    }
    // Deposita dinero en otras divisas indicando el valor de cambio
    public void depositar( float cantidad, float cambio) {
        this.saldo = this.saldo + (cantidad * cambio);
    }
    // Deposita dinero en euros
    public void retirar( float cantidad ) {
        this.saldo -= cantidad;
    }
    // Deposita dinero en otras divisas indicando el valor de cambio
    public void retirar( float cantidad, float cambio) {
        this.saldo -= (cantidad * cambio);
    }

    public void mostrarDatos() {
        System.out.println("Numero cuenta: " + this.numCuenta);
        System.out.println("Titular: " + this.titular);
        System.out.printf("Saldo %.2f\n", this.saldo);
    }
}
