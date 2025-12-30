package es.ipartek.ejercicioMapas2.exceptions;

public class AlumnoYaRegistradoException extends Exception {
    public AlumnoYaRegistradoException() {
        super("El alumno ya está registrado.");
    }
}
