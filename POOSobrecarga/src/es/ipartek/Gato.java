package es.ipartek;

public class Gato {

    // Atributos
    private String nombre;
    private String sonido;

    // Constructor parametrizado
    public Gato( String nombre, String sonido) {
        this( nombre );         // Invocar desde un constructor a otro
        this.sonido = sonido;
    }
    // Sobrecargado constructor
    public Gato( String nombre ) {
        this.nombre = nombre;
        this.sonido = "miau";
    }

    // Propiedad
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

    // Metodos
    public void maulla() {
        System.out.println("El gato hace " + this.sonido);
    }
    public void maulla( String sonido ) {
        System.out.println("El gato hace " + sonido);
    }
    public void maulla( int veces) {
        for( int i = 0; i < veces; i++) {
            System.out.println("El gato hace " + this.sonido);
        }
    }
    public void maulla( String sonido, int veces ) {
        for( int i = 0; i < veces; i++) {
            System.out.println("El gato hace " + sonido);
        }
    }

}
