package es.ipartek.EjercicioGenericos2.modelo;

public class PesoException extends Exception {
    public PesoException() {
        super("El peso excede los 20kg permitidos.");
    }
}
