package es.ipartek.EjercicioExcepciones1;

import java.util.Objects;

public class Tiempo {

    private int horas;
    private int minutos;
    private int segundos;

    public Tiempo () {}
    public Tiempo (int horas, int minutos, int segundos) throws HoraInvalidaException, MinutosInvalidoException, SegundosInvalidoException {
        setHoras(horas);
        setMinutos(minutos);
        setSegundos(segundos);
    }

    public Tiempo (int segundosTotales) throws Exception {
        setHoras(segundosTotales/3600);
        setMinutos((segundosTotales%3600)/60);
        setSegundos(((segundosTotales%3600)%60));
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) throws HoraInvalidaException {
        if (horas < 0 || horas > 23) {
            throw new HoraInvalidaException(horas);
        } else {
            this.horas = horas;
        }

    }

    public int getMinutos() {
        return minutos;
    }

    public void setMinutos(int minutos) throws MinutosInvalidoException {
        if (minutos < 0 || minutos > 59) {
            throw new MinutosInvalidoException();
        } else {
            this.minutos = minutos;
        }
    }

    public int getSegundos() {
        return segundos;
    }

    public void setSegundos(int segundos) throws SegundosInvalidoException {
        if (segundos < 0 || segundos > 59) {
            throw new SegundosInvalidoException();
        } else {
            this.segundos = segundos;
        }
    }

    public int getSegundosTotales() {
        return (horas*3600)+(minutos*60)+segundos;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Tiempo tiempo)) return false;
        return horas == tiempo.horas && minutos == tiempo.minutos && segundos == tiempo.segundos;
    }

    @Override
    public int hashCode() {
        return Objects.hash(horas, minutos, segundos);
    }

    @Override
    public String toString() {
        return String.format("%d:%d:%d", this.horas, this.minutos, this.segundos);
    }


}
