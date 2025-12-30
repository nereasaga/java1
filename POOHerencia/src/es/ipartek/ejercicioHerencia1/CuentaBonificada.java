package es.ipartek.ejercicioHerencia1;

public class CuentaBonificada extends Cuenta{

    private float bonificacion;

    public CuentaBonificada(String numCuenta, float saldo, float interes, float bonificacion) {
        super(numCuenta, saldo, interes);
        this.bonificacion = bonificacion;
    }

    @Override
    public String obtenerDetalles() {
        String msjOriginal = super.obtenerDetalles();
        String msjNuevo = String.format("""
                Bonificación: %.2f
                """, this.bonificacion);
        return msjOriginal+msjNuevo;
    }

    @Override
    public float calcularBeneficio() {
        return super.calcularBeneficio()+bonificacion;
    }
}
