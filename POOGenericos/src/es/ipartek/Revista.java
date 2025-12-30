package es.ipartek;

public class Revista {

    private String isbn;
    private int numeroPaginas;
    private String titulo;
    private EnumCategorias categoria;

    public Revista(String isbn, int numeroPaginas, String titulo, EnumCategorias categoria) {
        this.isbn = isbn;
        this.numeroPaginas = numeroPaginas;
        this.titulo = titulo;
        this.categoria = categoria;
    }
}
