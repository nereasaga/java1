package es.ipartek.modelo;

public class Paquete extends Entidad implements IMedible {

    private double alto;
    private double ancho;
    private double profundo;

    public Paquete(int id, double alto, double ancho, double profundo) {
        super(id);
        this.alto = alto;
        this.ancho = ancho;
        this.profundo = profundo;
    }


    @Override
    public double getMedida() {
        return ancho * alto * profundo;
    }

    @Override
    public String toString() {
        return "Paquete{" +
                "alto=" + alto +
                ", ancho=" + ancho +
                ", profundo=" + profundo +
                ", id=" + id +
                '}';
    }
}
