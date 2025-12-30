package es.ipartek.EjercicioExcepciones1;

public class SegundosInvalidoException extends Exception {
    public SegundosInvalidoException() {
        super("Los segundos están fuera de rango (0-59)");
    }
}
