package es.ipartek.ejercicioListas2;

public class Comando {
    private String nombre;
    private int numero;

    public Comando(String nombre, int numero) {
        this.nombre = nombre;
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return "Comando{" +
                "nombre='" + nombre + '\'' +
                ", numero=" + numero +
                '}';
    }
}
