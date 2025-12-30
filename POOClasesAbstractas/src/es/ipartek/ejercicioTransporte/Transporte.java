package es.ipartek.ejercicioTransporte;

public abstract class Transporte {

    protected int capacidad;
    protected float velocidadMaxima;

    public Transporte(int capacidad, float velocidadMaxima) {
        this.capacidad = capacidad;
        this.velocidadMaxima = velocidadMaxima;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public float getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public abstract float calcularTiempo( float distancia );

    public abstract float calcularCoste( float distancia );

    public void mostrarInfo() {
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Velocidad maxima " + velocidadMaxima + "km/h");
    }
}
