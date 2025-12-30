package es.ipartek;

import java.util.Scanner;

public class EjercicioOperadores1 {

    public static void main(String[] args) {

        // Aplicacion solicita: valor numerico entero
        // Aplicacion muestra:
        //  "EL AGUA ESTA HELADA ( si / no )"
        //  "EL AGUA ESTA LIQUIDA ( si / no )"
        //  "EL AGUA ESTA HIRVIENDO ( si / no )"

        // Declarada e instanciada;
        Scanner scr = new Scanner(System.in);

        String respuesta;
        int temperatura;

        System.out.println("Indica la temperatura: ");
        respuesta = scr.nextLine();
        temperatura = Integer.parseInt(respuesta);

        boolean helada = temperatura < 0;
        boolean liquida = temperatura >= 0 && temperatura <= 100;
        boolean vapor = temperatura > 100;

        System.out.println("El agua esta helada " + ((helada)?"SI":"NO") );
        System.out.println("El agua esta liquida " + ((liquida)?"SI":"NO"));
        System.out.println("El agua esta hirviendo " + ((vapor)?"SI":"NO"));

        System.out.println((helada)?"EL AGUA ESTA HELADA":
                           (liquida)?"EL AGUA ESTA LIQUIDA":"EL AGUA ES HIRVIENDO");



    }
}
