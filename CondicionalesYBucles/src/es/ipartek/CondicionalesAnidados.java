package es.ipartek;

import java.util.Scanner;

public class CondicionalesAnidados {

    public static void main(String[] args) {

        int t;
        Scanner scr = new Scanner(System.in);
        System.out.println("Indica la temperatura");
        t = Integer.parseInt(scr.nextLine());

        // Condicionales anidados en el ELSE ( condicionales encadenados )
        if ( t <= 0 ) {
            System.out.println("El agua está helada");
        } else if ( t > 0 && t < 100 ) {
            System.out.println("El agua está liquida");
        } else {
            System.out.println("El agua está hirviendo");
        }

        // Anidamiento en 1 rama
        boolean a = true;
        boolean b = true;

        if ( a ) {
            if ( b ) {
                System.out.println("A y B");
            }
        }
        if ( a && b ) {
            System.out.println("A y B");
        }

        if ( a ) {
            if ( b ) {
                System.out.println("A y B");
            } else {
                System.out.println("A Y !B");
            }
        } else {
            System.out.println("!A");
        }

        if ( a && b ) {
            System.out.println("A Y B");
        } else if ( a ) {
            System.out.println("A Y !B");
        } else if ( b ) {
            System.out.println("!A Y B");
        } else {
            System.out.println("!A y !B");
        }



    }
}
