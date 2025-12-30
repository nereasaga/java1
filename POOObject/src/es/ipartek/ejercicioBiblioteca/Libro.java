package es.ipartek.ejercicioBiblioteca;

import java.util.Objects;

public class Libro {

    private String ISBN;
    private String autor;
    private String titulo;

    public Libro(String ISBN, String autor, String titulo) {
        this.ISBN = ISBN;
        this.autor = autor;
        this.titulo = titulo;
    }

    public String getISBN() {
        return ISBN;
    }

    public String getAutor() {
        return autor;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String toString() {
        return "ISBN='" + ISBN + '\'' +
                ", autor='" + autor + '\'' +
                ", titulo='" + titulo + '\'';
    }

    /*
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Libro libro)) return false;
        return Objects.equals(ISBN, libro.ISBN);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(ISBN);
    }

     */
}
