package modelo;

public class Pelicula {

    private long id;
    private String titulo;
    private Genero genero;
    private boolean adulto;
    private int anyo;
    private int visionados;

    public Pelicula() {}

    public Pelicula(long id, String titulo, Genero genero, boolean adulto, int anyo, int visionados) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.adulto = adulto;
        this.anyo = anyo;
        this.visionados = visionados;
    }

    public Pelicula(String titulo, Genero genero, boolean adulto, int anyo) {
        this.titulo = titulo;
        this.genero = genero;
        this.adulto = adulto;
        this.anyo = anyo;
        this.visionados = visionados;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public boolean isAdulto() {
        return adulto;
    }

    public void setAdulto(boolean adulto) {
        this.adulto = adulto;
    }

    public int getAnyo() {
        return anyo;
    }

    public void setAnyo(int anyo) {
        this.anyo = anyo;
    }

    public int getVisionados() {
        return visionados;
    }

    public void setVisionados(int visionados) {
        this.visionados = visionados;
    }

    @Override
    public String toString() {
        return
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", genero=" + genero +
                ", adulto=" + adulto +
                ", anyo=" + anyo +
                ", visionados=" + visionados;
    }
}
