package es.ipartek.EjercicioGenericos1.modelo;

public class Temperatura implements IMedible {

    private double grados;

    public Temperatura(double grados) {
        this.grados = grados;
    }

    @Override
    public double getValor() {
        return grados;
    }
}
