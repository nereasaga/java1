package es.ipartek;

import java.util.Scanner;

public class EjercicioOperadores2 {
    public static void main(String[] args) {

        // Aplicación pide 2 temperaturas en Celsius
        // Muestra la mayor temp en F
        // C a F --> F = C * 9 / 5 + 32
        float temp1;
        float temp2;

        Scanner scr = new Scanner(System.in);
        System.out.println("Introduce temperatura 1 en C");
        temp1 = ((Float.parseFloat(scr.nextLine())) * 9.0f / 5) + 32;
        System.out.println("Introduce temperatura 2 en C");
        temp2 = ((Float.parseFloat(scr.nextLine())) * 9.0f / 5) + 32;
        System.out.println("La temperatura más alta es " + ((temp1 > temp2) ? temp1 : temp2) + " F");





    }
}
