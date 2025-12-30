package es.partek.ejercicioEstudiante;

public class EstudianteArray {

    public static final int EVALUACION_1 = 1;
    public static final int EVALUACION_2 = 2;
    public static final int EVALUACION_3 = 3;

    private String matricula;
    private String nombre;
    private float[] evaluaciones = new float[] {-1, -1, -1};

    public EstudianteArray(String matricula, String nombre) {
        this.matricula = matricula;
        this.nombre = nombre;
    }

    public boolean setEvaluacion( int evaluacion, float nota) {
        if ( nota >= 0 && nota <= 10 ) {
            this.evaluaciones[evaluacion-1] = nota;
            return true;
        } else return false;
    }

    public float getEvaluacion( int evaluacion ) {
        return this.evaluaciones[evaluacion-1];
    }

    public float[] getEvaluaciones() {
        return this.evaluaciones.clone();
    }

    public boolean isEvaluado( int evaluacion ) {
        return this.evaluaciones[evaluacion-1] != -1;
    }

    public boolean isTodoEvaluado() {
        return this.evaluaciones[0] != -1 &&
                this.evaluaciones[1] != -1 &&
                this.evaluaciones[2] != -1;

    }

    public float getPromedio() {
        return ( this.evaluaciones[0] + this.evaluaciones[1] + this.evaluaciones[2]) / 3.0f;
    }

    public boolean estaAprobado() {
        return ( getPromedio() >= 5.0f);
    }

    public void mostrarDatos() {
        String mensaje = String.format("""
                nombre %s
                matricula %s
                nota evaluacion 1 %.2f
                nota evaluacion 2 %.2f
                nota evaluacion 3 %.2f             
                """, nombre, matricula, evaluaciones[0], evaluaciones[1], evaluaciones[2]);
        System.out.println(mensaje);
    }



}
