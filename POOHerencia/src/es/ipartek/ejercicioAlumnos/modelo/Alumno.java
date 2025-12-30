package es.ipartek.ejercicioAlumnos.modelo;

public class Alumno extends Persona {

    protected String institucion;

    protected float calificacionMatematicas;
    protected float calificacionCastellano;
    protected float calificacionHistoria;

    /**
     *
     * @param nombre
     * @param apellidos
     * @param edad
     * @param mail
     * @param institucion
     * @param calificacionMatematicas
     * @param calificacionCastellano
     * @param calificacionHistoria
     */
    public Alumno(String nombre,
                  String apellidos,
                  int edad,
                  String mail,
                  String institucion,
                  float calificacionMatematicas,
                  float calificacionCastellano,
                  float calificacionHistoria) {
        super(nombre, apellidos, edad, mail);
        this.institucion = institucion;
        this.calificacionMatematicas = calificacionMatematicas;
        this.calificacionCastellano = calificacionCastellano;
        this.calificacionHistoria = calificacionHistoria;
    }

    public String getInstitucion() {
        return institucion;
    }

    public float getCalificacionMatematicas() {
        return calificacionMatematicas;
    }

    public float getCalificacionCastellano() {
        return calificacionCastellano;
    }

    public float getCalificacionHistoria() {
        return calificacionHistoria;
    }

    public float calcularPromedio() {
        return (this.calificacionCastellano + this.calificacionHistoria + this.calificacionMatematicas) / 3.0f;
    }

    @Override
    public String toString() {
        return super.toString() +
                " institucion='" + institucion + '\'' +
                ", calificacionMatematicas=" + calificacionMatematicas +
                ", calificacionCastellano=" + calificacionCastellano +
                ", calificacionHistoria=" + calificacionHistoria;
    }
}
