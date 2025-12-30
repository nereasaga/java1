package es.ipartek.ejercicioGeocoordenadas;

public class MinutoInvalidoException extends Exception {
    public MinutoInvalidoException() {
        super("Los minutos deben estar entre 0 y 59.");
    }
}
