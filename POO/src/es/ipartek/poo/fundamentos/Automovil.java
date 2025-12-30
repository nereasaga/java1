package es.ipartek.poo.fundamentos;

public class Automovil {

    // Atributos - características de cada uno de los objetos
    // Atributos de identidad
    private String matricula;
    private String modelo;
    private String color;
    private int puertas = 3;
    private double cilindrada;
    // Atributo de estado
    boolean arrancado;

    // Constructor predeterminado, predefinido, está aunque no se vea
    // Lo indicamos explícitamente si tenemos constructor parametrizado y necesitamos poder
    // instanciar el objeto tanto con como sin argumentos
     public Automovil() {}

    // Constructor parametrizado ( al menos params para atributos de identidad)
    public Automovil(String matricula, String modelo, String color, int puertas, double cilindrada) {
        // Atributo identidad
        this.matricula = matricula;
        this.modelo = modelo;
        this.color = color;
        this.setPuertas(puertas);
        this.cilindrada = cilindrada;
        // Atributo estado
        this.arrancado = false;
    }
    // Propiedades
    public String getMatricula() {
         return this.matricula;
    }

    public void setMatricula(String matricula) {
         this.matricula = matricula;
    }

    public String getModelo() {
         return modelo;
    }

    public void setModelo(String modelo) {
         this.modelo = modelo;
    }

    public int getPuertas() {
         return puertas;
    }

    public void setPuertas(int puertas) {
         if (puertas > 0 && puertas <= 7) this.puertas = puertas;
    }

    public boolean isArrancado() {
         return this.arrancado;
    }



    public void arrancar() {
        this.arrancado = true;
    }

    public void parar() {
        this.arrancado = false;
    }

}
