package es.ipartek;

import java.util.Scanner;

public class CondicionalesAnidadas {

    public static void main(String[] args) {

        int t;

        Scanner scr = new Scanner(System.in);
        System.out.println("Indica la temperatura");
        t = Integer.parseInt(scr.nextLine());

        // Condicionales anidadas en el ELSE (condicionales encadenadas)
        if (t <= 0) {
            System.out.println("El agua está helada");
        } else if (t > 0 && t < 100) {
            System.out.println("El agua está líquida");
        } else {
            System.out.println("El agua está hirviendo");
        }

        // Anidamiento en una 1 rama
        boolean a = true;
        boolean b = true;

        if (a) {
            if (b) {
                System.out.println("A y B");
            }
        }

        if ( a && b) {
            System.out.println("A y B");
        }

        if (a ) {
            if (b) {
                System.out.println("A y B");
            } else {
                System.out.println("A y !B");
            }
        } else {
            System.out.println("!A");
            }

        if (a && b) {
            System.out.println("A y B");
        } else if (a) {
            System.out.println("A y !B");
        } else if (b) {
            System.out.println("!A y B");
        } else {
            System.out.println("!A y !B");
        }

    }

}
