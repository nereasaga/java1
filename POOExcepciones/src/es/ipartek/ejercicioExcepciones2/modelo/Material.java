package es.ipartek.ejercicioExcepciones2.modelo;

import java.util.Objects;

public abstract class Material {

    protected String titulo;
    protected int anoPublicacion;

    public Material(String titulo, int anoPublicacion) {
        this.titulo = titulo;
        this.anoPublicacion = anoPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacion() {
        return anoPublicacion;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Material material)) return false;
        return anoPublicacion == material.anoPublicacion && Objects.equals(titulo, material.titulo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, anoPublicacion);
    }


}
