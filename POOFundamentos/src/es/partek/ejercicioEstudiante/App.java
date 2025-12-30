package es.partek.ejercicioEstudiante;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        int evaluacion;
        float calificacion;
        EstudianteSinArray obj = new EstudianteSinArray("102939", "Petrov");
        do {
            System.out.println("Indica evaluacion 1,2,3: ");
            evaluacion = Integer.parseInt(scr.nextLine());
            if ( !obj.isEvaluado(evaluacion)) {
                System.out.println("Indica calificacion: ");
                calificacion = Float.parseFloat(scr.nextLine());
                if (obj.setEvaluacion(evaluacion, calificacion)) {
                    System.out.println("Evaluacion calificada");
                } else {
                    System.out.println("Error en los valores");
                }
            } else System.out.println("Evaluacion ya calificada");
        } while( !obj.isTodoEvaluado());

        System.out.println("Evaluacion 1º " + obj.getEvaluacion(EstudianteSinArray.EVALUACION_1));
        System.out.println("Evaluacion 2º " + obj.getEvaluacion(EstudianteSinArray.EVALUACION_2));
        System.out.println("Evaluacion 3º " + obj.getEvaluacion(EstudianteSinArray.EVALUACION_3));
        System.out.println("Media: " + obj.getPromedio());
        System.out.println("Aprobado: " + obj.estaAprobado());
    }
}
