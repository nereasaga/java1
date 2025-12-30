package es.ipartek;

import java.util.Scanner;

public class EjercicioCadena2 {
    public static void main(String[] args) {

        // Solicitar cadena con horas:minutos:segundos      ej 13:45:27
        // Muestre el total de segundos
        // h * 3600 + m * 60 + s

        int segundos;
        int minutos;
        int horas;

        String respuesta;
        String[] valores;


        Scanner scr = new Scanner(System.in);
        System.out.println("Introduce hh:mm:ss");
        respuesta = scr.nextLine();



        valores = respuesta.split(":");

        if (valores.length == 3) {
            segundos = Integer.parseInt(valores[2]);
            minutos = Integer.parseInt(valores[1]);
            horas = Integer.parseInt(valores[0]);

            if ((segundos >= 0) && (segundos <= 60) && (minutos >= 0) && (minutos <= 60) && (horas >= 0) && (horas <= 24)) {

                int segundosTotal = segundos + (minutos * 60) + (horas * 3600);

                System.out.printf("Los segundos totales son %d\n", segundosTotal);

            } else {
                System.out.println("Escribe una hora válida");
            }
        } else {
            System.out.println("Escribe un formato válido");
        }
    }
}