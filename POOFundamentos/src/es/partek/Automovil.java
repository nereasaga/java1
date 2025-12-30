package es.partek;

public class Automovil {

    // ATRIBUTOS ------------------------------------------------------------
    // Características de cada uno de los objetos
    // Atributos de identidad => identifican cada objeto diferenciandolos
    private String matricula;
    private String modelo;
    private String color;
    private int puertas = 3;
    private double cilindrada;
    // Atributos de estado => temporales y circunstanciales ( condiciones del objeto )
    boolean arrancado;

    // CONSTRUCTORES -------------------------------------------------------------------
    // Constructor predeterminado ( debe añadirse una vez definimos constructor con parametros,
    // para poder instanciar el objeto sin argumentos )
    public Automovil() { }

    // Constructor parametrizado ( al menos parametros para los atributos de identidad )
    public Automovil( String matricula, String modelo, String color, int puertas, double cilindrada ) {
        // Atributo identidad
        this.matricula = matricula;
        this.modelo = modelo;
        this.color = color;
        this.setPuertas(puertas);
        this.cilindrada = cilindrada;
        // Atributo estado
        this.arrancado = false;
    }

    // PROPIEDADES -----------------------------------
    public String getMatricula() {
        return this.matricula;
    }
    // Las propiedades SET pueden omitirse si no deseamos permitir la modificación de los atributos
    // una vez instanciado el objeto
    public void setMatricula( String matricula ) {
        this.matricula = matricula;
    }
    public String getModelo() {
        return this.modelo;
    }
    public void setModelo( String modelo ) {
        this.modelo = modelo;
    }
    public double getCilindrada() {
        return this.cilindrada;
    }
    public void setCilindrada( double cilindrada ) {
        if ( cilindrada > 0.0f) {
            this.cilindrada = cilindrada;
        }
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public int getPuertas() {
        return this.puertas;
    }
    public void setPuertas( int puertas ) {
        if ( puertas > 0 && puertas <= 7 ) {
            this.puertas = puertas;
        }
    }
    // Si la propiedad es booleana la propiedad empieza por "is"
    public boolean isArrancado() {
        return this.arrancado;
    }
    // No hay propiedad setArrancado() pues hay dos métodos arrancar() y parar() que lo
    // gestionan

    // METODOS ---------------------------------------------
    // arrancar() y parar() que lo gestionan
    public void arrancar() {
        this.arrancado = true;
    }
    public void parar() {
        this.arrancado = false;
    }

}
