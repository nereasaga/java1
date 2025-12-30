package es.ipartek.modelo;

// Representa la funcionalidad asociada a poder obtener una impresion de "algo".
public interface IImprimible {

    // Constantes
    String DIN_A4 = "DIN_A4";
    String DIN_A5 = "DIN_A5";
    String DIN_A6 = "DIN_A6";

    // Métodos del interfaz
    void imprimir();


}
