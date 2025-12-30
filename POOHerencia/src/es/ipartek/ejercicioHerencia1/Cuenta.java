package es.ipartek.ejercicioHerencia1;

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

    public void setNumCuenta(String numCuenta) {
        this.numCuenta = numCuenta;
    }

    public void setInteres(float interes) {
        this.interes = interes;
    }

    public void comprar(float cantidad) {
        this.saldo -= cantidad;
    }

    public void ingresar(float cantidad) {
        this.saldo += cantidad;
    }

    public String obtenerDetalles() {
        return String.format("""
                Número de cuenta: %s
                Saldo: %.2f
                Interés: %.2f
                """, this.numCuenta, this.saldo, this.interes);
    }

    public float calcularBeneficio() {
        float saldoFinal = this.saldo+ (this.interes*(this.saldo/100));
        return saldoFinal;
    }
}
