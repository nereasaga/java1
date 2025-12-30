package modelo;

import java.util.Objects;

public class Empleado {

    private long idempleado;
    private String dni;
    private String nombre;
    private float sueldo;
    private Departamento departamento;

    public Empleado() {}

    public Empleado(String dni, String nombre, float sueldo, Departamento departamento) {
        this.dni = dni;
        this.nombre = nombre;
        this.sueldo = sueldo;
        this.departamento = departamento;
    }

    public Empleado(long idempleado, String dni, String nombre, float sueldo, Departamento departamento) {
        this.idempleado = idempleado;
        this.dni = dni;
        this.nombre = nombre;
        this.sueldo = sueldo;
        this.departamento = departamento;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public long getIdempleado() {
        return idempleado;
    }

    public void setIdempleado(long idempleado) {
        this.idempleado = idempleado;
    }

    public float getSueldo() {
        return sueldo;
    }

    public void setSueldo(float sueldo) {
        this.sueldo = sueldo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Empleado empleado)) return false;
        return idempleado == empleado.idempleado;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idempleado);
    }

    @Override
    public String toString() {
        return String.format("ID: %d, DNI: %s, Nombre: %s, Sueldo: %.2f, Departamento: %s\n",
                idempleado, dni, nombre, sueldo, departamento.getNombre());
    }
}
