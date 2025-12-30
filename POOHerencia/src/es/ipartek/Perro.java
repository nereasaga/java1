package es.ipartek;

public class Perro extends Animal {
    private String raza;

    public Perro(String nombre, String raza) {
        // Invocar al constructor de la clase base -> pasamos sus parámetros e nicializa los atributos heredados
        super(nombre);
        this.raza = raza;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    @Override
    public void mostrarDetalle() {
        super.mostrarDetalle();
        System.out.println("Raza: " + this.raza);
    }
}
