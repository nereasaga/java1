package es.ipartek.ejercicioCuentas;

public class CuentaBonificada extends Cuenta {

    private float bonificacion;

    public CuentaBonificada( String cuenta, float saldo, float interes, float bonificacion ) {
        super( cuenta, saldo, interes );
        this.bonificacion = bonificacion;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + String.format("Bonificacion: %.2f", bonificacion );
    }

    @Override
    public float calcularBeneficio() {
        return super.calcularBeneficio() + bonificacion;
    }
}
