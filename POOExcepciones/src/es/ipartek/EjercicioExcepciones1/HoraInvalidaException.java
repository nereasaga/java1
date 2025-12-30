package es.ipartek.EjercicioExcepciones1;

public class HoraInvalidaException extends Exception {
    public HoraInvalidaException(int hora) {
        super("La hora " + hora + " está fuera de rango. (0-23)");
    }
}
