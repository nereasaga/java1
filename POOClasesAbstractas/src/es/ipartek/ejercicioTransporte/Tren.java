package es.ipartek.ejercicioTransporte;

public class Tren extends Transporte implements IEcoEvaluable{

    protected float costoKilometro;

    public Tren(int capacidad, float velocidadMaxima, float costoKilometro) {
        super(capacidad, velocidadMaxima);
        this.costoKilometro = costoKilometro;
    }

    public float getCostoKilometro() {
        return costoKilometro;
    }

    @Override
    public float calcularTiempo(float distancia) {
        return distancia / velocidadMaxima;
    }

    @Override
    public float calcularCoste(float distancia) {
        return costoKilometro * distancia;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("TREN");
        super.mostrarInfo();
        System.out.println("Coste/Km " + this.costoKilometro);
    }

    @Override
    public double calcularEmisionesCO2(float distancia) {
        return distancia * IEcoEvaluable.EMISION_TREN;
    }
}
