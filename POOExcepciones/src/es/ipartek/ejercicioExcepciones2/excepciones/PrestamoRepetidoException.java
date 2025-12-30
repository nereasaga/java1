package es.ipartek.ejercicioExcepciones2.excepciones;

public class PrestamoRepetidoException extends Exception {
    public PrestamoRepetidoException() {
        super("El usuario ya tiene el material.");
    }
}
