package es.ipartek.modelo;

// Clase Circulo hereda de FiguraColoreada e implementa interfaces ISuperficieMedible y IImprimible
public class Circulo extends FiguraColoreada implements ISuperficieMedible, IImprimible {

    protected float radio;

    public Circulo(String identificador, float latitud, float longitud, String color, float radio) {
        super(identificador, latitud, longitud, color);
        this.radio = radio;
    }

    public float getRadio() {
        return radio;
    }

    // Redefinición del metodo abstracto heredado de Figura -> FiguraColoreada
    @Override
    public double calcularLongitud() {
        return 2.0 * Math.PI * radio;
    }

    // Implementacion del metodo del interfaz ISuperficieMedible
    @Override
    public double calcularArea() {
        return Math.PI * Math.pow( radio, 2.0);
    }

    // Implementación del metodo del interfaz IImprimible
    @Override
    public void imprimir() {
        System.out.println("Esto es un circulo de radio " + this.radio);
    }
}
