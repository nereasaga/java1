package es.ipartek.ejercicioAlumnos.modelo;

public class AlumnoTransferido extends Alumno {

    protected String institucionOrigen;

    public AlumnoTransferido(String nombre,
                             String apellidos,
                             int edad,
                             String mail,
                             String institucion,
                             float calificacionMatematicas,
                             float calificacionCastellano,
                             float calificacionHistoria,
                             String institucionOrigen) {
        super(nombre, apellidos, edad, mail, institucion, calificacionMatematicas, calificacionCastellano, calificacionHistoria);
        this.institucionOrigen = institucionOrigen;
    }

    public String getInstitucionOrigen() {
        return institucionOrigen;
    }

    @Override
    public String toString() {
        return super.toString() +
                " institucionOrigen='" + institucionOrigen + '\'';
    }
}
