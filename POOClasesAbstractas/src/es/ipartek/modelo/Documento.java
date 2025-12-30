package es.ipartek.modelo;

// Clase Documento implementa el interfaz IImprimible
public class Documento implements IImprimible {

    protected String cabecera;
    protected String cuerpo;
    protected String pie;

    public Documento(String cabecera, String cuerpo, String pie) {
        this.cabecera = cabecera;
        this.cuerpo = cuerpo;
        this.pie = pie;
    }

    public String getCabecera() {
        return cabecera;
    }

    public String getCuerpo() {
        return cuerpo;
    }

    public String getPie() {
        return pie;
    }

    // Implementación del metodo del interfaz IImprimible
    @Override
    public void imprimir() {
        System.out.println("Cabecera: " + this.cabecera);
        System.out.println("Cuerpo: " + this.cuerpo);
        System.out.println("Pie: " + this.pie);
    }
}
