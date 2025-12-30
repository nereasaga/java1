package es.ipartek.ejercicioMapas2.exceptions;

public class AsignaturaNoRegistradaException extends Exception {
    public AsignaturaNoRegistradaException() {
        super("La asignatura no está registrada");
    }
}
