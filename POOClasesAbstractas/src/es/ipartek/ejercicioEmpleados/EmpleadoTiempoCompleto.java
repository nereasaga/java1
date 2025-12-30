package es.ipartek.ejercicioEmpleados;

public class EmpleadoTiempoCompleto extends Empleado {

    protected float salarioFijo;

    public EmpleadoTiempoCompleto(String nombre, float salarioBase, float salarioFijo) {
        super(nombre, salarioBase);
        this.salarioFijo = salarioFijo;
    }

    @Override
    public float calcularSalario() {
        return salarioFijo + salarioBase;
    }

    @Override
    public String toString() {
        return super.toString() + "EmpleadoTiempoCompleto{" +
                "salarioFijo=" + salarioFijo +
                '}';
    }
}
