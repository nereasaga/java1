package es.ipartek;

import java.util.Arrays;

public class ArraysDeclaracion {
    public static void main(String[] args) {

        // Declaración de Array con tamaño
//        Declara un array con capacidad para 10 valores
        int[] numeros = new int[10];
        // Asignar valor a primera posición
        numeros[0] = 10;
        // Asignar valor a última posición
        numeros[numeros.length -1] = 100;
        System.out.println(Arrays.toString(numeros));

        // Instanciar array de 5 booleanos
        boolean[] comprobaciones = new boolean[5];
        comprobaciones[2] = true;
        System.out.println(Arrays.toString(comprobaciones));

        // Instanciando array de 10 cadenas
        String[] nombres = new String[10];
        // Asignar valores a cada posición
        nombres[0] = "María";
        System.out.println(nombres[0]);
        nombres[1] = "Luisa";
        System.out.println(Arrays.toString(nombres));

        // Declaración explícita de Arrays
//        int[] ganadora = new int[6];
//        ganadora[0] = 2;
//        ganadora[1] = 20;
//        ganadora[2] = 23;
//        ganadora[3] = 30;
//        ganadora[4] = 32;
//        ganadora[5] = 43;

        // Instancia de un array de 6 enteros de manera explicita
        int[] ganadora = new int[] {2, 20, 23, 30, 32, 43};
        System.out.println(Arrays.toString(ganadora));

        String[] alumnos = new String[] {"José", "María", "Jesús"};
        System.out.println(Arrays.toString(alumnos));
    }
}
