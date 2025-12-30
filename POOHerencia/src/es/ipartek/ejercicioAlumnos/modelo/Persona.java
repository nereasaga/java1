package es.ipartek.ejercicioAlumnos.modelo;

public class Persona {
    protected String nombre;
    protected String apellidos;
    protected int edad;
    protected String mail;

    public Persona(String nombre, String apellidos, int edad, String mail) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.mail = mail;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    @Override
    public String toString() {
        return "nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", edad=" + edad +
                ", mail='" + mail + '\'';
    }
}
