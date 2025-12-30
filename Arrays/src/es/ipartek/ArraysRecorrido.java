package es.ipartek;

import java.util.Scanner;

public class ArraysRecorrido {
    public static void main(String[] args) {

        final int LIMITE = 5;

        // Declaración
        String[] nombres;               // variable nombres (Stack / pila) -> null (no apunta a nada)
        // Instanciación
        nombres = new String[LIMITE];        // Se crea el array en Heap y se asigna a "nombres"

        Scanner scr = new Scanner(System.in);
        // Bucle de relleno
        for (int i = 0 ; i < LIMITE ; i++) {
            System.out.printf("Introduce nombre nº %d: \n", i+1);
            nombres[i] = scr.nextLine();
        }
        // Bucle de visualización
        for ( String nombre : nombres) {
            System.out.println(nombre);
        }

    }
}
