package es.ipartek.EjercicioGenericos2.modelo;

public class CapacidadException extends Exception {
    public CapacidadException() {
        super("No es posible añadir más de 5 productos.");
    }
}
