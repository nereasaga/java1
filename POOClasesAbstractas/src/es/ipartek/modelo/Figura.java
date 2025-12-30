package es.ipartek.modelo;

// Una clase abstracta representa un concepto abstracto en la cabeza de la jerarquía de herencia
// Su finalidad es servir de PATRON para definir las propiedades y métodos que DEBEN implementar
// el resto de clases de la jerarquía


// Una clase abstracta NO ES INSTANCIABLE, NO representa una entidad de información concreta, sólo un patrón

// Una clase PUEDE SER ABSTRACTA por voluntad del desarrollador añadiendo la palabra clave abstract a su declaración
// aunque no tenga ningun metodo abstracto

// PERO si tiene al menos un metodo abstracto SERA OBLIGATORIAMENTE abstracta

public abstract class Figura {

    protected String identificador;
    protected float latitud;
    protected float longitud;

    public Figura(String identificador, float latitud, float longitud) {
        this.identificador = identificador;
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public String getIdentificador() {
        return identificador;
    }

    public float getLatitud() {
        return latitud;
    }

    public float getLongitud() {
        return longitud;
    }

    // Metodo abstracto -> Es un metodo declarado pero SIN CODIGO
    // Representa operaciones que no pueden ser implementadas en la clase abstracta pero que deben estar presentes
    // ( y redefinidas ) en sus subclases
    abstract public double calcularLongitud();

}
