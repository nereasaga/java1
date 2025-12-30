package es.ipartek.EjercicioGenericos1.modelo;

public class Velocidad implements IMedible {

    private double kms;

    public Velocidad(double kms) {
        this.kms = kms;
    }

    @Override
    public double getValor() {
        return kms;
    }
}
