package es.ipartek;

import java.util.Scanner;

public class EjercicioEnvolvente2 {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        int num1;
        int num2;
        float result;

        System.out.println("Escribe un número: ");
        num1 = Integer.parseInt(scr.nextLine());
        System.out.println("Escribe otro número: ");
        num2 = Integer.parseInt(scr.nextLine());

        result = (float)num1/num2;

        // System.out.println(num1 + " / " + num2 + " = " + (num1/num2));
        System.out.println(num1 + " / " + num2 + " = " + result);

    }
}
