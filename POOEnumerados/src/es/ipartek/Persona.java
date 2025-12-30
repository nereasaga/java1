package es.ipartek;

public class Persona {



    private String nombre;
    private EstadoCivil estado;

    public Persona(String nombre, EstadoCivil estado) {
        this.nombre = nombre;
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public EstadoCivil getEstado() {
        return estado;
    }

    //public float pagarImpuesto(float cantidad, float porcentaje) {
    //    return (cantidad * porcentaje)/100;
    //}

    public float pagarImpuesto(float cantidad) {
        return cantidad * this.estado.getTasa();
    }
}
