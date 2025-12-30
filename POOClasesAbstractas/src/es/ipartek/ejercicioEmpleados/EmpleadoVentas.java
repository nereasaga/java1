package es.ipartek.ejercicioEmpleados;

public class EmpleadoVentas extends Empleado {

    protected int numeroVentas;
    protected float comisionPorVenta;

    public EmpleadoVentas(String nombre, float salarioBase, int numeroVentas, float comisionPorVenta) {
        super(nombre, salarioBase);
        this.numeroVentas = numeroVentas;
        this.comisionPorVenta = comisionPorVenta;
    }

    public int getNumeroVentas() {
        return numeroVentas;
    }

    public float getComisionPorVenta() {
        return comisionPorVenta;
    }


    @Override
    public float calcularSalario() {
        return this.salarioBase + ( this.numeroVentas * this.comisionPorVenta);
    }

    @Override
    public String toString() {
        return super.toString() + "EmpleadoVentas{" +
                "numeroVentas=" + numeroVentas +
                ", comisionPorVenta=" + comisionPorVenta +
                '}';
    }
}
