package es.ipartek.ejercicioCuentas;

public class Cliente {

    private String dni;
    private String nombre;
    private String mail;
    private Cuenta[] cuentas;

    public Cliente(String dni, String nombre, String mail, Cuenta[] cuentas) {
        this.dni = dni;
        this.nombre = nombre;
        this.mail = mail;
        this.cuentas = cuentas;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMail() {
        return mail;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public void setCuentas(Cuenta[] cuentas) {
        this.cuentas = cuentas;
    }

    public Cuenta[] getCuentas() {
        return cuentas;
    }

    public float obtenerCapital() {
        float capital = 0.0f;
        for( Cuenta cuenta: cuentas) {
            capital += cuenta.getSaldo();
        }
        return capital;
    }

    // Retornar el total de los descuentos asociados a las cuentas Oro que tenga el usuario
    public float obtenerDescuentos() {
        float totalDescuentos = 0.0f;
        for( Cuenta cuenta : this.cuentas) {
            if ( cuenta instanceof CuentaOro objCuentaOro ) {
                totalDescuentos += objCuentaOro.getDescuento();
            }
        }
        return totalDescuentos;
    }

    public String obtenerDetalles() {
        StringBuilder sbr = new StringBuilder();

        // Añado detalles del cliente
        sbr.append(String.format("dni: %s nombre: %s mail %s\n", dni, nombre, mail));
        // Añado detalles de cada una de las cuentas
        for( Cuenta cuenta: cuentas) {
            sbr.append( cuenta.obtenerDetalles()  + "\n");
        }
        // Añado el capital
        sbr.append(String.format("Capital %.2f", obtenerCapital()));
        return sbr.toString();
    }

    // Retorna una cadena con los datos de todas las cuentas bonificadas
    public String obtenerDetallesBonificadas() {
        StringBuilder sbr = new StringBuilder();
        for( Cuenta objCuenta : this.cuentas ) {
            if ( objCuenta instanceof CuentaBonificada) {
                sbr.append(objCuenta.obtenerDetalles() + "\n");
            }
        }
        return sbr.toString();
    }
}
