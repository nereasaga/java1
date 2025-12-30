package es.ipartek.ejercicioAlumnos.modelo;

public class Profesor extends Persona {

    protected String asignatura;
    protected Alumno alumnoTutorizado;

    public Profesor(String nombre, String apellidos, int edad, String mail, String asignatura) {
        super(nombre, apellidos, edad, mail);
        this.asignatura = asignatura;
    }

    public void tutoriza( Alumno alumnoTutorizado) {
        this.alumnoTutorizado = alumnoTutorizado;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public Alumno getAlumnoTutorizado() {
        return alumnoTutorizado;
    }

    @Override
    public String toString() {
        return super.toString() +
                " asignatura='" + asignatura + '\'' +
                ", alumnoTutorizado=" + ((alumnoTutorizado != null) ? alumnoTutorizado : "NO tiene");
    }
}
