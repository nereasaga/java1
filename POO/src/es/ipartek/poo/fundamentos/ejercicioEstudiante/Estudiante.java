package es.ipartek.poo.fundamentos.ejercicioEstudiante;

import java.util.Arrays;

public class Estudiante {
    /* 
    Atributos: Nombre, matrícula, calificacion de 3 calificaciones (1ª, 2ª, 3ª)
    Constructor: crear sin parametros o indicando nombre y matrícula
    Propiedades: get set nombre, matrícula, evals (double 0-10)
    Métodos: isEvaluado(1) -> true/false, 
            promedio() -> nota media de las 3 evals, 
            isAprobado() -> T/F promedio >= 5
         */
    
    private String nombre;
    private String matricula;
    private double[] calificaciones = new double[3];
    
    Estudiante () {}

    Estudiante(String nombre, String matricula) {
        this.setNombre(nombre);
        this.setMatricula(matricula);
        calificaciones[0] = -1;
        calificaciones[1] = -1;
        calificaciones[2] = -1;

    }

    public String getNombre() {
        return nombre;
    }

    public boolean setNombre(String nombre) {
        this.nombre = nombre;
        return true;
    }

    public String getMatricula() {
        return matricula;
    }

    public boolean setMatricula(String matricula) {
        this.matricula = matricula;
        return true;
    }

    public double getCalificaciones(int evaluacion) {
        return calificaciones[evaluacion-1];
    }

    public String getCalificaciones() {
        return Arrays.toString(calificaciones);
    }

    public boolean setCalificacion(int evaluacion, double calificacion) {
        if (calificacion>= 0 && calificacion<=10) {
            this.calificaciones[evaluacion-1] = calificacion;
            return true;
        } else {
            return false;
        }
    }

    public boolean isEvaluado(int evaluacion) {
        return calificaciones[evaluacion-1] >= 0;
    }

    public double promedio() {
        return (calificaciones[0]+calificaciones[1]+calificaciones[2])/3;
    }

    public boolean isAprobado() {
        return this.promedio() >= 5;
    }

}
