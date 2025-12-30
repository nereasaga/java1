package es.ipartek;

public class Animal {
    private String nombre;

    public Animal() {}

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void emitirSonido() {
        System.out.println(this.nombre + " hace un ruido.");
    }

    public void mostrarDetalle() {
        System.out.println("Nombre: " + this.nombre);
    }
}
