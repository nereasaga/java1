package es.ipartek.EjercicioExcepciones1;

public class MinutosInvalidoException extends Exception {
    public MinutosInvalidoException() {
        super("Los minutos están fuera de rango (0-59)");
    }
}
