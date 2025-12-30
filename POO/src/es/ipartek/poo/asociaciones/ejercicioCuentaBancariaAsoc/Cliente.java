package es.ipartek.poo.asociaciones.ejercicioCuentaBancariaAsoc;

import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {
    private String dni;
    private String nombre;
    private String mail;
    private LocalDate fechaNacimiento;

    public Cliente(String nombre, String mail, String dni, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.mail = mail;
        this.dni = dni;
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
        return String.format("""
                DNI: %s
                Nombre: %s
                Mail: %s
                Fecha nacimiento: %s
                """, this.dni, this.nombre, this.mail, formateador.format(this.fechaNacimiento));
    }
}
