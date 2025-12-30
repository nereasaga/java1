package es.ipartek;

public class Comic {

    private String isbn;
    private boolean esColor;
    private int numeroPaginas;
    private String titulo;

    public Comic() {
        this.numeroPaginas = 0;
        this.esColor = false;
        this.isbn = "";
        this.titulo = titulo;
    }

    public Comic(String isbn, boolean esColor, String titulo, int numeroPaginas) {
        this.isbn = isbn;
        this.esColor = esColor;
        this.titulo = titulo;
        this.numeroPaginas = numeroPaginas;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isEsColor() {
        return esColor;
    }

    public void setEsColor(boolean esColor) {
        this.esColor = esColor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "Comic{" +
                "isbn='" + isbn + '\'' +
                ", esColor=" + esColor +
                ", numeroPaginas=" + numeroPaginas +
                ", titulo='" + titulo + '\'' +
                '}';
    }
}
