package es.ipartek.ejercicioHerencia1;

public class Cliente {

    private String dni;
    private String nombre;
    private String mail;
    private Cuenta[] cuentas;

    public Cliente(String dni, String nombre, String mail) {
        this.dni = dni;
        this.nombre = nombre;
        this.mail = mail;
    }

    public Cuenta[] getCuentas() {
        return cuentas;
    }

    public void setCuentas(Cuenta[] cuentas) {
        this.cuentas = cuentas;
    }

    public float obtenerCapital() {
        float saldoFinal = 0;
        for (Cuenta cuenta : this.cuentas) {
            saldoFinal += cuenta.getSaldo();
        }
        return saldoFinal;
    }

    public String obtenerDetalles() {
        StringBuilder sbr = new StringBuilder();
        sbr.append(String.format("""
                DNI: %s
                Nombre: %s
                Mail: %s             
                """, this.dni, this.nombre, this.mail));
        for (Cuenta cuenta : cuentas) {
            sbr.append(cuenta.obtenerDetalles());
        }
        return sbr.toString();
    }

    public float obtenerDescuentos() {
        float desc = 0;
        for (Cuenta cuenta : this.cuentas) {
            if (cuenta instanceof CuentaOro) desc += ((CuentaOro) cuenta).getDescuento();
        }
        return desc;
    }

    public String obtenerDettalesBonificadas() {
        StringBuilder sbr = new StringBuilder();
        for (Cuenta cuenta : cuentas) {
            if (cuenta instanceof CuentaBonificada) sbr.append(cuenta.obtenerDetalles());
        }
        return sbr.toString();
    }
}
