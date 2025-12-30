package es.ipartek.ejercicioExcepciones2.excepciones;

public class MaterialYaPrestadoException extends Exception {
    public MaterialYaPrestadoException() {
        super("El material ya está prestado.");
    }
}
