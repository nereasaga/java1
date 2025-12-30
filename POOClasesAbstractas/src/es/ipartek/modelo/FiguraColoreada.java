package es.ipartek.modelo;

// Esta clase es abstracta ya que no redefine el metodo abstracto heredado calcularLongitud()
// heredado de la clase base Figura

// Recordatorio: Cualquier clase con un metodo abstracto ( propio o heredado ) es ABSTRACTA
public abstract class FiguraColoreada extends Figura {

    protected String color;

    public FiguraColoreada(String identificador, float latitud, float longitud, String color) {
        super(identificador, latitud, longitud);
        this.color = color;
    }

    public String getColor() {
        return color;
    }
}
