package es.ipartek.modelo;

// Clase Linea hereda de FiguraColoreada e implementa las interfaces ISuperficieMedible y IImprimible
// Una clase puede implementar múltiples interfaces al mismo tiempo.
public class Rectangulo extends FiguraColoreada implements ISuperficieMedible, IImprimible {

    protected double ancho;
    protected double alto;

    public Rectangulo(String identificador, float latitud, float longitud, String color, double ancho, double alto) {
        super(identificador, latitud, longitud, color);
        this.ancho = ancho;
        this.alto = alto;
    }

    // Redefinición del metodo abstracto heredado de Figura -> FiguraColoreada
    @Override
    public double calcularLongitud() {
        return 2 * ( ancho + alto);
    }

    // Implementacion del metodo del interfaz ISuperficieMedible
    @Override
    public double calcularArea() {
        return this.ancho * this.alto;
    }

    // Implementación del metodo del interfaz IImprimible
    @Override
    public void imprimir() {
        System.out.println("Esto es un rectangulo de altura " + alto + " y ancho " + ancho);
    }
}
