package es.ipartek.poo.asociaciones.ejercicioCuentaBancariaAsoc;

public class CuentaBancaria {
    public final static float DOLAR = 0.85f;
    public final static float PESO = 0.046f;
    public final static float LIBRA = 1.14f;

    private String numCuenta;
    private Cliente titular;
    private float saldo;

    public CuentaBancaria(String numCuenta, Cliente titular) {
        this.numCuenta = numCuenta;
        this.titular = titular;
        saldo = 0.0f;
    }

    public CuentaBancaria(String numCuenta, Cliente titular, float saldo) {
        this(numCuenta, titular);
        this.saldo = saldo;
    }

    public String getNumCuenta() {
        return numCuenta;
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

    public boolean depositar(float cantidad) {
        if (cantidad > 0) {
            saldo+= cantidad;
            return true;
        } else {
            return false;
        }
    }

    public boolean depositar(float cantidad, float cambio) {
        if (cantidad > 0) {
            saldo += (cantidad*cambio);
            return true;
        } else {
            return false;
        }
    }

    public boolean retirar(float cantidad) {
        if (cantidad > 0) {
            saldo -= cantidad;
            return true;
        } else {
            return false;
        }
    }

    public boolean retirar(float cantidad, float cambio) {
        if (cantidad > 0) {
            saldo -= (cantidad * cambio);
            return true;
        } else {
            return false;
        }
    }

    public boolean transferir(CuentaBancaria destino, float cantidad) {
        if (cantidad > 0) {
            this.saldo -= cantidad;
            destino.saldo += cantidad;
            return true;
        } else {
            return false;
        }
    }

    public boolean transferir(CuentaBancaria destino, float cantidad, float comision) {
        if (cantidad > 0) {
            this.saldo -= cantidad;
            destino.saldo += (cantidad-comision);
            return true;
        } else {
            return false;
        }
    }

    public String mostrarDatos() {
        return  String.format(
                """
                        Número de cuenta: %s
                        Titular: 
                        %s
                        Saldo: %.2f
                
                        """, this.numCuenta, this.titular.obtenerDatos(), this.saldo
        );
    }
}
