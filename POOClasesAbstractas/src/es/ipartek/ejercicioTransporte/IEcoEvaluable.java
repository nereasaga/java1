package es.ipartek.ejercicioTransporte;

public interface IEcoEvaluable {

    float EMISION_AUTOBUS = 0.4f;
    float EMISION_TREN = 0.1f;

    double calcularEmisionesCO2( float distancia );

}
