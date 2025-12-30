package es.ipartek.ejercicioMapas2.exceptions;

public class AlumnoNoRegistradoException extends Exception {
    public AlumnoNoRegistradoException() {
        super("El alumno no está registrado");
    }
}
