package es.ipartek.ejercicioTransporte;

public class Avion extends Transporte {

    protected float costeBase;
    protected float costeKilometro;


    public Avion(int capacidad, float velocidadMaxima, float costeBase, float costeKilometro) {
        super(capacidad, velocidadMaxima);
        this.costeBase = costeBase;
        this.costeKilometro = costeKilometro;
    }

    public float getCosteBase() {
        return costeBase;
    }

    public float getCosteKilometro() {
        return costeKilometro;
    }


    @Override
    public float calcularTiempo(float distancia) {
        return (distancia / velocidadMaxima) + 0.5f;
    }

    @Override
    public float calcularCoste(float distancia) {
        return costeBase + ( costeKilometro * distancia );
    }

    @Override
    public void mostrarInfo() {
        System.out.println("AVION");
        super.mostrarInfo();
        System.out.println("Coste Base " + this.costeBase);
        System.out.println("Coste kilometro " + this.costeKilometro);
    }
}
