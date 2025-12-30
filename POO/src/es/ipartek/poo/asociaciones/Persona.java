package es.ipartek.poo.asociaciones;

public class Persona {
    private String nombre;
    private int edad;
    // Asociación
    private Perro mascota;
    private Gato[] gatos;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public Persona(String nombre, int edad, Perro mascota) {
        this(nombre, edad);
        this.mascota = mascota;
    }

    public Persona(String nombre, int edad, Perro mascota, Gato[] gatos) {
        this(nombre, edad, mascota);
        this.gatos = gatos;
    }

    public Persona(String nombre, int edad, Gato[] gatos) {
        this(nombre, edad);
        this.gatos = gatos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Perro getMascota() {
        return mascota;
    }

    public void setMascota(Perro mascota) {
        this.mascota = mascota;
    }

    public Gato[] getGatos() {
        return gatos;
    }

    public void setGatos(Gato[] gatos) {
        this.gatos = gatos;
    }
}
