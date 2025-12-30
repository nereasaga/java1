package es.partek.ejercicioEstudiante;

public class EstudianteSinArray {

    public static final int EVALUACION_1 = 1;
    public static final int EVALUACION_2 = 2;
    public static final int EVALUACION_3 = 3;

    private float evaluacion1;
    private float evaluacion2;
    private float evaluacion3;

    private String matricula;
    private String nombre;

    public EstudianteSinArray(String matricula, String nombre) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.evaluacion1 = -1;
        this.evaluacion2 = -1;
        this.evaluacion3 = -1;
    }

    public boolean setEvaluacion( int evaluacion, float nota) {
        boolean resultado = true;
        if ( nota >= 0 && nota <= 10 ) {
            switch (evaluacion) {
                case 1:
                    this.evaluacion1 = nota; break;
                case 2:
                    this.evaluacion2 = nota; break;
                case 3:
                    this.evaluacion3 = nota; break;
                default:
                    resultado = false;
            }
        } else resultado = false;
        return resultado;
    }

    public float getEvaluacion( int evaluacion ) {
        float resultado = 0.0f;
        switch (evaluacion) {
            case 1:
                resultado = this.evaluacion1; break;
            case 2:
                resultado = this.evaluacion2; break;
            case 3:
                resultado = this.evaluacion3; break;
        }
        return resultado;
    }

    public float[] getEvaluaciones() {
        return new float[] { this.evaluacion1, this.evaluacion2, this.evaluacion3};
    }

    public boolean isEvaluado( int evaluacion ) {
        boolean resultado = false;
        switch (evaluacion) {
            case 1:
                resultado = ( this.evaluacion1 != -1); break;
            case 2:
                resultado = ( this.evaluacion2 != -1); break;
            case 3:
                resultado = ( this.evaluacion3 != -1); break;
        }
        return resultado;
    }

    public boolean isTodoEvaluado() {
        return this.evaluacion1 != -1 && this.evaluacion2 != -1 && this.evaluacion3 != -1;

    }

    public float getPromedio() {
        return ( this.evaluacion1 + this.evaluacion2 + this.evaluacion3  ) / 3.0f;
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
                """, nombre, matricula, evaluacion1, evaluacion2, evaluacion3);
        System.out.println(mensaje);
    }



}
