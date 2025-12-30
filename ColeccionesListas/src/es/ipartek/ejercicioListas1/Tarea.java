package es.ipartek.ejercicioListas1;

import java.time.LocalDate;
import java.util.Objects;

public class Tarea implements Comparable<Tarea>{
    private String nombre;
    private int prioridad;
    private LocalDate fecha;

    public Tarea(String nombre, int prioridad, LocalDate fecha) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.fecha = fecha;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Tarea tarea)) return false;
        return prioridad == tarea.prioridad && Objects.equals(nombre, tarea.nombre) && Objects.equals(fecha, tarea.fecha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, prioridad, fecha);
    }

    @Override
    public String toString() {
        return "Tarea{" +
                "nombre='" + nombre + '\'' +
                ", prioridad=" + prioridad +
                ", fecha=" + fecha +
                '}';
    }

    @Override
    public int compareTo(Tarea o) {
        return Integer.compare(this.prioridad, o.prioridad);
    }
}
