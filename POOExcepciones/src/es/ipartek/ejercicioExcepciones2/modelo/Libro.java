package es.ipartek.ejercicioExcepciones2.modelo;

public class Libro extends Material implements IPrestable {
    protected String autor;
    protected boolean estaPrestado;

    public Libro(String titulo, int anoPublicacion, String autor) {
        super(titulo, anoPublicacion);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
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
                Libro: 
                Título: %s
                Año publicación: %s
                Autor: %s
                """, this.titulo, this.anoPublicacion, this.autor);
    }
}
