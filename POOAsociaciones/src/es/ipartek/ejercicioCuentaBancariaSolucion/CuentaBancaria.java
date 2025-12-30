package es.ipartek.ejercicioCuentaBancariaSolucion;

public class CuentaBancaria {

    public static final float PESO = 0.046f;
    public static final float DOLAR = 0.85f;
    public static final float LIBRA = 1.14f;

    private String numCuenta;
    private Cliente titular;
    private float saldo;

    public CuentaBancaria( String numCuenta, Cliente titular ) {
        this.numCuenta = numCuenta;
        this.titular = titular;
        this.saldo = .0f;
    }

    public CuentaBancaria( String numCuenta, Cliente titular, float saldo) {
        this( numCuenta, titular);
        this.saldo = saldo;
    }

    public String getNumCuenta() {
        return numCuenta;
    }

    public void setNumCuenta(String numCuenta) {
        this.numCuenta = numCuenta;
    }

    public Cliente getTitular() {
        return titular;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }

    public float getSaldo() {
        return saldo;
    }

    public void depositar( float cantidad ) {
        this.saldo += cantidad;
    }
    public void depositar( float cantidad, float cambio) {
        this.saldo += cantidad * cambio;
    }

    public void retirar( float cantidad ) {
        this.saldo -= cantidad;
    }
    public void retirar( float cantidad, float cambio ) {
        this.saldo -= cantidad * cambio;

    }

    public void transferir( CuentaBancaria destino, float cantidad) {
        this.saldo -= cantidad;
        destino.saldo += cantidad;
    }
    public void transferir( CuentaBancaria destino, float cantidad, float comision) {
        this.saldo -= cantidad;
        destino.saldo += (cantidad - comision);
    }

    public String obtenerDatos() {
        return String.format("""
                Cuenta %s
                Titular %s
                Saldo %.2f""", this.numCuenta, this.titular.obtenerDatos(), this.saldo);
    }
}
