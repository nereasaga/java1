package es.ipartek;

public class Contenedor<T> {

    private T contenido;

    public T getContenido() {
        return this.contenido;
    }
    public void setContenido( T valor ){
        this.contenido = valor;
    }

    @Override
    public String toString() {
        return "Contenedor{" +
                "contenido=" + contenido +
                '}';
    }
}
