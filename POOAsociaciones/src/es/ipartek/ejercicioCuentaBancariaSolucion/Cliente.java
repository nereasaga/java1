package es.ipartek.ejercicioCuentaBancariaSolucion;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {

    // Atributos
    private String dni;
    private String nombre;
    private String mail;
    private LocalDate fechaNacimiento;

    public Cliente(String dni, String nombre, String mail, LocalDate fechaNacimiento) {
        this.dni = dni;
        this.nombre = nombre;
        this.mail = mail;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String obtenerDatos() {
        DateTimeFormatter formateador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String resultado = String.format("""
                Dni: %s
                Nombre: %s
                Mail: %s
                Nacimiento: %s
                """, this.dni, this.nombre, this.mail, formateador.format(this.fechaNacimiento));
        return resultado;
    }
}
