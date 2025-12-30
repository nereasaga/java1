package es.ipartek;

import java.util.Arrays;
import java.util.Scanner;



public class EjercicioArrays4 {


    public static int solicitarCalificacion( String nombre_alumno) {

        boolean calificacion_ok;
        String respuesta;
        Scanner scr = new Scanner(System.in);
        do {
            System.out.println("Introduzca la calificacion entre 0 y 10 para " + nombre_alumno );
            respuesta = scr.nextLine();
            calificacion_ok = respuesta.matches("(10|[0-9])");
            if ( !calificacion_ok) {
                System.out.println("Error. Calificacion incorrecta");
            }
        } while ( !calificacion_ok );
        return Integer.parseInt(respuesta);
    }

    /*
    public static int solicitarCalificacion( String nombre_alumno ) {
        int calificacion = 0;
        boolean calificacion_ok;
        Scanner scr = new Scanner(System.in);
        do {
            System.out.println("Introduzca la calificacion entre 0 y 10 para " + nombre_alumno );
            calificacion = Integer.parseInt(scr.nextLine());
            calificacion_ok = ( calificacion >= 0 && calificacion <= 10 );
            if ( !calificacion_ok) {
                System.out.println("Error. Calificacion incorrecta");
            }
        } while ( !calificacion_ok );
        return calificacion;
    }
     */
    public static void main(String[] args) {

        final int LONGITUD = 5;

        Scanner scr = new Scanner(System.in);
        String[] nombres = new String[LONGITUD];
        int[] calificaciones = new int[LONGITUD];

        for( int i = 0; i < LONGITUD; i++) {
            // Solicitar el nombre del alumno e introducirlo en el array de nombres
            System.out.println("Indica el nombre del alumno");
            nombres[i] = scr.nextLine();
            // Solicitar la calificacion del alumno e introducirla en el array de calificaciones
            calificaciones[i] = solicitarCalificacion(nombres[i]);
        }
        System.out.println(Arrays.toString(nombres));
        System.out.println(Arrays.toString(calificaciones));

        // Nombre de alumno con calificacion inferior y su calificacion
        // Obtener la posicion de la menor calificacion en el array de calificaciones
        int pos_min = Libreria.obtenerPosMin(calificaciones);
        int nota_minima = calificaciones[pos_min];              // calificacion minima
        String nombre_minimo = nombres[pos_min];
        System.out.printf("El alumno con menor nota fue %s con nota %d\n", nombre_minimo, nota_minima);

        // Nombre de alumno con calificacion superior y su calificacion
        int pos_max = Libreria.obtenerPosMax(calificaciones);
        int nota_maxima = calificaciones[pos_max];              // calificacion minima
        String nombre_maximo = nombres[pos_max];
        System.out.printf("El alumno con mayor nota fue %s con nota %d\n", nombre_maximo, nota_maxima);

        // Obtencion nota media y recuento de aprobados
        int aprobados = 0;
        double media = 0.0;
        for( int calificacion: calificaciones) {
            if ( calificacion >= 5 ) {
                aprobados++;
            }
            media += calificacion;
        }
        System.out.printf("El nº de aprobados es %d\n", aprobados);
        media /= LONGITUD;
        System.out.printf("La media es %f\n", media);
    }
}
