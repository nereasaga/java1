package modelo;

import java.util.Objects;

public class Departamento {

    private long iddepartamento;
    private String nombre;

    public Departamento() {}

    public Departamento(String nombre) {
        this.nombre = nombre;
    }

    public Departamento(long iddepartamento, String nombre) {
        this.iddepartamento = iddepartamento;
        this.nombre = nombre;
    }

    public long getIddepartamento() {
        return iddepartamento;
    }

    public void setIddepartamento(long iddepartamento) {
        this.iddepartamento = iddepartamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Departamento that)) return false;
        return iddepartamento == that.iddepartamento;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(iddepartamento);
    }

    @Override
    public String toString() {
        return String.format("ID: %d, Nombre: %s\n", iddepartamento, nombre);
    }
}
