package es.ipartek.poo.asociaciones;

public class Gato {
    // Atributos
    private String nombre;
    private String sonido;

    public Gato() {}

    public Gato(String nombre, String sonido) {
        this(nombre);           // Invocar desde un constructor a otro
        this.sonido = sonido;
    }

    public Gato(String nombre) {
        this.nombre = nombre;
        this.sonido = "Miau";
    }

    // Propiedades


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSonido() {
        return sonido;
    }

    public void setSonido(String sonido) {
        this.sonido = sonido;
    }

    // Métodos
    public void maulla() {
        System.out.println("El gato hace " + this.sonido);
    }
    public void maulla(String sonido) {
        System.out.println("El gato hace " + sonido);
    }
    public void maulla(String sonido, int veces) {
        for (int i = 0; i < veces; i++) {
            System.out.println("El gato hace " + sonido);
        }
    }
    public void maulla(int veces) {
        for (int i = 0; i < veces; i++) {
            System.out.println("El gato hace " + this.sonido);
        }
    }

}
