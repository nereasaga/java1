package es.partek.ejercicioRectangulo;

public class Rectangulo {

    // Atributos base y altura ( no deben ser negativos )
    // Añadir constructor parametrizado
    // Propiedades get/set
    // Metodos:
    //      calcularArea()
    //      calcularPerimetro()
    //      esCuadrado()
    //      mostrar()

    // Atributos
    private float base;
    private float altura;

    public Rectangulo() { }

    // Constructor
    public Rectangulo( float base, float altura) {
        this.setBase(base);
        this.setAltura(altura);
    }

    // Propiedades
    public float getBase() {
        return this.base;
    }
    public boolean setBase( float base ) {
        if ( base >= 0.0 ) {
            this.base = base;
            return true;
        } else return false;
    }
    public float getAltura() {
        return this.altura;
    }
    public boolean setAltura( float altura ) {
        if ( altura >= 0.0f ) {
            this.altura = altura;
            return true;
        } else return false;
    }

    // Metodos
    public boolean isCuadrado() {
        return this.base == this.altura;
    }


    public float calcularArea() {
        return this.base * this.altura;
    }

    public float calcularPerimetro() {
        return 2 * ( this.base + this.altura );
    }

    public String mostrar() {
        return String.format("Rectangulo tiene base %.2f y altura %.2f", base, altura );
    }



}
