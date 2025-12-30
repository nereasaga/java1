package es.ipartek.EjercicioGenericos1.modelo;

public class Masa implements IMedible {

    private double kg;

    public Masa(double kg) {
        this.kg = kg;
    }

    @Override
    public double getValor() {
        return kg;
    }
}
