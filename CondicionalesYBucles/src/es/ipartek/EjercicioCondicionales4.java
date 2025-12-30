package es.ipartek;

import java.util.Scanner;

public class EjercicioCondicionales4 {
    public static void main(String[] args) {

        /* Crea una aplicación que solicite al usuario la longitud de los lados A, B y C de un triángulo,
        y nos muestre a continuación el tipo de triángulo con el que se corresponde, tal que:


Equilatero si todos los lados son iguales
Isósceles si solo dos lados son iguales
Escaleno si todos los lados son distintos
La aplicación debe mostrar al final los lados del triángulo y su tipo en una línea del tipo:

"Los lados del triángulo son A = xxx, B = xxx, C = xxx, y es de tipo yyyyyyyy." */

        int a;
        int b;
        int c;
        String tipo;

        Scanner scr = new Scanner(System.in);
        System.out.println("Introduce la longitud del lado A: ");
        a = Integer.parseInt(scr.nextLine());
        System.out.println("Introduce la longitud del lado B: ");
        b = Integer.parseInt(scr.nextLine());
        System.out.println("Introduce la longitud del lado C: ");
        c = Integer.parseInt(scr.nextLine());

        if (a == b && b == c) {
            tipo = "equilátero";
        } else if (a == b || b == c || c == a) {
            tipo = "isósceles";
        } else {
            tipo = "escaleno";
        }

        System.out.printf("Los lados del triángulo son A = %d, B = %d, C = %d y el tipo de triángulo es %s", a, b, c, tipo);

    }
}
