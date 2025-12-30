package es.ipartek.modelo;

public class Producto extends Entidad implements IMedible{

    private double peso;

    public Producto(int id, double peso) {
        super(id);
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "peso=" + peso +
                ", id=" + id +
                '}';
    }

    @Override
    public double getMedida() {
        return peso;
    }
}
