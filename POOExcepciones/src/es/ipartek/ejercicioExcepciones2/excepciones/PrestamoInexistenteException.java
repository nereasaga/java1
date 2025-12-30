package es.ipartek.ejercicioExcepciones2.excepciones;

public class PrestamoInexistenteException extends Exception {
    public PrestamoInexistenteException() {
        super("El usuario no tiene el material.");
    }
}
