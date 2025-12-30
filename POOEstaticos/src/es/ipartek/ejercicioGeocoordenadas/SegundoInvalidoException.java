package es.ipartek.ejercicioGeocoordenadas;

public class SegundoInvalidoException extends Exception {
    public SegundoInvalidoException() {
        super("Los segundos deben estar entre 0 y 59.");
    }
}
