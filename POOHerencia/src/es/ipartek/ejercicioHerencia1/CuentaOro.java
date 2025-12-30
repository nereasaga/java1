package es.ipartek.ejercicioHerencia1;

public class CuentaOro extends Cuenta{

    private float descuento;

    public CuentaOro(String numCuenta, float saldo, float interes, float descuento) {
        super(numCuenta, saldo, interes);
        this.descuento = descuento;
    }

    public float getDescuento() {
        return descuento;
    }

    @Override
    public void comprar(float cantidad) {
        super.comprar(cantidad-((cantidad/100)*this.descuento));
    }

    @Override
    public String obtenerDetalles() {
        String msjOriginal = super.obtenerDetalles();
        String msjNuevo = String.format("""
                Descuento: %.2f
                """, this.descuento);
        return msjOriginal+msjNuevo;
    }
}
