package es.ipartek;

import java.util.Objects;

public class Persona {

    private String dni;
    private String nombre;

    public Persona(String dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return String.format("Dni: %s, Nombre: %s", this.dni, this.nombre);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Persona persona)) return false;
        return Objects.equals(dni, persona.dni) && Objects.equals(nombre, persona.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni, nombre);
    }

    //    @Override
//    public boolean equals(Object obj) {
//        if (obj instanceof Persona p) {
//          return this.dni.equals(p.dni) && this.nombre.equals(p.nombre);
//        } else {
//            return false;
//        }
//    }
//
//    @Override
//    public int hashCode() {
//        int hashNombre = this.nombre.hashCode();
//        int hashDni = this.dni.hashCode();
//
//    }
}
