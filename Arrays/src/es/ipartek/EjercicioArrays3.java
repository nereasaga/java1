package es.ipartek;

import java.util.Arrays;
import java.util.Scanner;

public class EjercicioArrays3 {
    public static void main(String[] args) {
        /* Crea una aplicación que solicite al usuario 10 nombres, y después muestre:

Una lista con los nombres de más de 5 letras
Una lista con los nombres que empiezan por "A"
         */
        Scanner scr = new Scanner(System.in);
        String[] nombres = new String[10];
        int contA = 0;
        int cont5 = 0;
        int indiceA = 0;
        int indice5 = 0;


        for (int i = 0 ; i < 10 ; i++) {
            System.out.println("Introduce un nombre: ");
            nombres[i] = scr.nextLine();
        }
        System.out.println("Nombres de más de 5 letras: ");
        for (String nombre : nombres) {
            if (nombre.length() > 5) {
                System.out.println(nombre);
                cont5++;
            }
        }
        System.out.println("Nombres que empiezan por \"A\"");
        for (String nombre : nombres) {
            if (nombre.charAt(0) == 'A' ) {
                System.out.println(nombre);
                contA++;
            }
        }

        String[] nombres5 = new String[cont5];
        String[] nombresA = new String[contA];

        for (String nombre : nombres) {
            if (nombre.length() > 5) {
                nombres5[indice5] = nombre;
                indice5++;
            }
            if (nombre.startsWith("A")) {
                nombresA[indiceA] = nombre;
                indiceA++;
            }
        }
        System.out.println(Arrays.toString(nombres5));
        System.out.println(Arrays.toString(nombresA));



    }
}
