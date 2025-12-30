package es.ipartek.ejercicioPolimorfismo;

public class LibroDigital extends Libro{

    private float tamano;

    public LibroDigital(String ISBN, String autor, String titulo, float tamano) {
        super(ISBN, autor, titulo);
        this.tamano = tamano;
    }

    public float getTamano() {
        return tamano;
    }

    @Override
    public String toString() {
        return super.toString() + " Tamaño=" + tamano;
    }
}
