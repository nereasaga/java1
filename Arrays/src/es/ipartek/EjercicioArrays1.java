package es.ipartek;

import java.util.Arrays;
import java.util.Scanner;

public class EjercicioArrays1 {
    public static void main(String[] args) {
        /*Crea una aplicación que dado un array de valores enteros, muestre:

Los valores en posiciones pares del array
Los valores pares presentes en el array

         */
        Scanner scr = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0 ; i < 10 ; i++) {
            System.out.println("Introduce un número: ");
            numeros[i] = Integer.parseInt(scr.nextLine());
        }

        System.out.println("Números introducidos: " + Arrays.toString(numeros));

        System.out.printf("Números en posiciones pares: ");
        for (int i = 0 ; i < 10 ; i = i+2) {
            System.out.printf(" %d ", numeros[i]);
        }

        System.out.println();
        System.out.print("Números pares: ");
        for (int numero : numeros) {
            if (numero % 2 == 0) System.out.printf(" %d ", numero);
        }
    }
}
