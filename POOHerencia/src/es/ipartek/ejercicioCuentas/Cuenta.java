package es.ipartek.ejercicioCuentas;

public class Cuenta {

    private String numCuenta;
    private float saldo;
    private float interes;

    public Cuenta(String numCuenta, float saldo, float interes) {
        this.numCuenta = numCuenta;
        this.saldo = saldo;
        this.interes = interes;
    }

    public String getNumCuenta() {
        return numCuenta;
    }

    public float getSaldo() {
        return saldo;
    }

    public float getInteres() {
        return interes;
    }

    public void setInteres(float interes) {
        this.interes = interes;
    }

    public void setNumCuenta(String numCuenta) {
        this.numCuenta = numCuenta;
    }

    public void ingresar( float cantidad ) {
        this.saldo += cantidad;
    }

    public void comprar( float cantidad ) {
        this.saldo -= cantidad;
    }

    public String obtenerDetalles() {
        return String.format("Cuenta: %s Saldo %.2f Interes %.2f", numCuenta, saldo, interes);
    }

    public float calcularBeneficio() {
        return this.saldo + ( this.saldo * (this.interes/ 100.0f ));
    }

}
