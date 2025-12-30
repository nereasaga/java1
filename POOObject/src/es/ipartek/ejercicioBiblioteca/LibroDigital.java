package es.ipartek.ejercicioBiblioteca;

public class LibroDigital extends Libro {

    private float tamaño;

    public LibroDigital(String ISBN, String autor, String titulo, float tamaño) {
        super(ISBN, autor, titulo);
        this.tamaño = tamaño;
    }

    public float getTamaño() {
        return tamaño;
    }

    @Override
    public String toString() {
        return super.toString() +
                "tamaño=" + tamaño;
    }
}
