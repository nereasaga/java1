package es.ipartek.ejercicioExcepciones2.modelo;

public class Revista extends Material implements IPrestable{

    protected int numEdicion;
    protected boolean estaPrestado;

    public Revista(String titulo, int anoPublicacion, int numEdicion) {
        super(titulo, anoPublicacion);
        this.numEdicion = numEdicion;
    }

    public int getNumEdicion() {
        return numEdicion;
    }

    @Override
    public void prestar() {
        this.estaPrestado = true;
    }

    @Override
    public void devolver() {
        this.estaPrestado = false;
    }

    @Override
    public boolean estaPrestado() {
        return this.estaPrestado;
    }

    @Override
    public String toString() {
        return String.format("""
                Revista: 
                Título: %s
                Año publicación: %s
                Número edición: %s
                """, this.titulo, this.anoPublicacion, this.numEdicion);
    }
}
