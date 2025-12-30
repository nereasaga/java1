package es.ipartek;

public class Gato extends Animal {
    private boolean cazador;

    public Gato(String nombre, boolean cazador) {
        super(nombre);
        this.cazador = cazador;
    }

    public boolean isCazador() {
        return cazador;
    }

    public void setCazador(boolean cazador) {
        this.cazador = cazador;
    }

    @Override
    public void mostrarDetalle() {
        super.mostrarDetalle();
        System.out.println("El gato " + ((this.cazador)?"es cazador":"no es cazador"));
    }
}
