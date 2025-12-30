package es.ipartek.ejercicioEmpleados;

public abstract class Empleado {

    protected String nombre;
    protected float salarioBase;

    public Empleado(String nombre, float salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public String getNombre() {
        return nombre;
    }

    public float getSalarioBase() {
        return salarioBase;
    }

    public abstract float calcularSalario();

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", salarioBase=" + salarioBase +
                '}';
    }
}
