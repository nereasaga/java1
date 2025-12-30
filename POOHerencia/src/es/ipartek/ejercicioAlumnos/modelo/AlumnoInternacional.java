package es.ipartek.ejercicioAlumnos.modelo;

public class AlumnoInternacional extends Alumno {

    protected String paisOrigen;
    protected float calificacionIdioma;

    public AlumnoInternacional(String nombre, String apellidos, int edad, String mail, String institucion, float calificacionMatematicas, float calificacionCastellano, float calificacionHistoria, String paisOrigen, float calificacionIdioma) {
        super(nombre, apellidos, edad, mail, institucion, calificacionMatematicas, calificacionCastellano, calificacionHistoria);
        this.paisOrigen = paisOrigen;
        this.calificacionIdioma = calificacionIdioma;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public float getCalificacionIdioma() {
        return calificacionIdioma;
    }

    @Override
    public float calcularPromedio() {
        return (this.calificacionIdioma +
                this.calificacionCastellano +
                this.calificacionHistoria +
                this.calificacionMatematicas) / 4.0f;
    }

    @Override
    public String toString() {
        return super.toString() +
                " paisOrigen='" + paisOrigen + '\'' +
                ", calificacionIdioma=" + calificacionIdioma;
    }
}
