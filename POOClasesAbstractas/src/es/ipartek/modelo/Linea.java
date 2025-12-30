package es.ipartek.modelo;

// Clase Linea hereda de FiguraColoreada e implementa el interfaz IImprimible
public class Linea extends FiguraColoreada implements IImprimible{

    protected double medida;

    public Linea(String identificador, float latitud, float longitud, String color, double medida) {
        super(identificador, latitud, longitud, color);
        this.medida = medida;
    }

    // Redefinición del metodo abstracto heredado de Figura -> FiguraColoreada
    @Override
    public double calcularLongitud() {
        return this.medida;
    }

    // Implementación del metodo del interfaz IImprimible
    @Override
    public void imprimir() {
        System.out.println("Esto es una linea de longitud " + medida);
    }
}
