package es.ipartek;

public class GatoDomestico extends Gato {
    private boolean vacunado;

    public GatoDomestico(String nombre, boolean cazador, boolean vacunado) {
        super(nombre, cazador);
        this.vacunado = vacunado;
    }

    public GatoDomestico( String nombre, boolean vacunado) {
        super(nombre,false);
        this.vacunado= vacunado;
    }

    public boolean isVacunado() {
        return vacunado;
    }

    public void setVacunado(boolean vacunado) {
        this.vacunado = vacunado;
    }

    @Override
    public void mostrarDetalle() {
        super.mostrarDetalle();
        System.out.println("El gato " + ((this.vacunado)?"está vacunado.":"no está vacunado."));
    }
}
