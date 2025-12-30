package es.ipartek;

import java.util.Scanner;

public class Entrada {
    public static void main(String[] args) {

        String nombre;

        // Declaración
        Scanner scr;
        // Instancia
        scr = new Scanner(System.in);
        // Obtención de valor
        System.out.println("Dime tu nombre: ");
        nombre = scr.nextLine();
        System.out.println("Tu nombre es " + nombre);

    }
}
