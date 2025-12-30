package es.ipartek;

import java.util.Scanner;

public class EjercicioBucles1 {
    public static void main(String[] args) {

        // Una app que solicita al usuario un valor numérico de manera repetida hasta que se indique un valor negativo
        // la app debe mostrar el sumatorio de todos los valores introducidos excepto el último

        Scanner scr = new Scanner(System.in);
        int sum = 0;
        int sum2 = 0;
        int number;

        do {
            System.out.println("Introduce un número");
            number = Integer.parseInt(scr.nextLine());
            if (number >= 0) sum += number;
        } while (number >= 0);
        System.out.println(sum);


        System.out.println("Introduce un número");
        number = Integer.parseInt(scr.nextLine());
        while (number >= 0) {
            sum2 += number;
            System.out.println("Introduce otro número");
            number = Integer.parseInt(scr.nextLine());
        }
        System.out.println(sum2);




    }
}
