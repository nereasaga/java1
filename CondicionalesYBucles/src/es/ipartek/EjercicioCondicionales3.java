package es.ipartek;

import java.util.Scanner;

public class EjercicioCondicionales3 {
    public static void main(String[] args) {
        // La app solicita al usuario una nota decimal y debe mostrarse la calificación correspondiente
        // 0 - <5 : Suspenso
        // 5 - <6 : Suficiente
        // 6 - <7 : Bien
        // 7 - <8 : Notable
        // 9 - <10 : Sobresaliente
        // 10 : Matrícula de honor
        // Si el valor es diferente debe mostrarse el mensaje "Nota fuera de rango"

        float nota;

        Scanner scr = new Scanner(System.in);
        System.out.println("Introduce una nota decimal");
        nota = Float.parseFloat(scr.nextLine());

        if (nota >= 0 && nota < 5) {
            System.out.println("Suspenso");
        } else if (nota >= 5 && nota < 6) {
            System.out.println("Suficiente");
        } else if (nota >= 6 && nota < 7) {
            System.out.println("Bien");
        } else if (nota >= 7 && nota <8) {
            System.out.println("Notable");
        } else if (nota >= 8 && nota < 9) {
            System.out.println("Notable");
        } else if (nota >= 9 && nota < 10) {
            System.out.println("Sobresaliente");
        } else if (nota == 10) {
            System.out.println("Matrícula de honor");
        } else {
            System.out.println("Nota fuera de rango");
        }

    }
}
