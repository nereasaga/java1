package es.ipartek.ejercicioEmpleados;

public class EmpleadoPorHoras extends Empleado {

    protected int horasTrabajadas;
    protected float costeHora;

    public EmpleadoPorHoras(String nombre, float salarioBase, int horasTrabajadas, float costeHora) {
        super(nombre, salarioBase);
        this.horasTrabajadas = horasTrabajadas;
        this.costeHora = costeHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public float getCosteHora() {
        return costeHora;
    }

    @Override
    public float calcularSalario() {
        return this.salarioBase + ( this.costeHora * this.horasTrabajadas);
    }

    @Override
    public String toString() {
        return super.toString() + "EmpleadoPorHoras{" +
                "horasTrabajadas=" + horasTrabajadas +
                ", costeHora=" + costeHora +
                '}';
    }
}
