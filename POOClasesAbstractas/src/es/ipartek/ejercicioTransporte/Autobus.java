package es.ipartek.ejercicioTransporte;

public class Autobus extends Transporte implements IEcoEvaluable {

    protected float tarifaBase;
    protected int numParadas;

    public Autobus(int capacidad, float velocidadMaxima, float tarifaBase, int numParadas) {
        super(capacidad, velocidadMaxima);
        this.tarifaBase = tarifaBase;
        this.numParadas = numParadas;
    }

    public float getTarifaBase() {
        return tarifaBase;
    }

    public int getNumParadas() {
        return numParadas;
    }


    @Override
    public float calcularTiempo(float distancia) {
        return (distancia / velocidadMaxima) *  ( 5 + numParadas);
    }

    @Override
    public float calcularCoste(float distancia) {
        return this.tarifaBase;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("AVION");
        super.mostrarInfo();
        System.out.println("Tarifa base " + this.tarifaBase);
        System.out.println("Num Plazas " + this.numParadas);
    }

    @Override
    public double calcularEmisionesCO2(float distancia) {
        return distancia * IEcoEvaluable.EMISION_AUTOBUS;
    }
}
