package es.ipartek.ejercicioCuentas;

public class CuentaOro extends Cuenta {

    private float descuento;

    public CuentaOro(String numCuenta, float saldo, float interes, float descuento) {
        super(numCuenta, saldo, interes);
        this.descuento = descuento;
    }

    public float getDescuento() {
        return this.descuento;
    }

    @Override
    public void comprar(float cantidad) {
        super.comprar(cantidad - descuento);
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + String.format(" Descuento en compras: %.2f", descuento);
    }
}
