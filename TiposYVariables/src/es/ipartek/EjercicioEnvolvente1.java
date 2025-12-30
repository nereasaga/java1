package es.ipartek;

import java.util.Scanner;

public class EjercicioEnvolvente1 {
    public static void main(String[] args) {
        Scanner scr;
        scr = new Scanner(System.in);
        System.out.println("Dime tu nombre: ");
        String nombre = scr.nextLine();
        System.out.println("Dime tu edad: ");
        String edad = scr.nextLine();
        int edadNumero = Integer.parseInt(edad);
        System.out.println("el año que viene tendrás " + (edadNumero+1));

    }
}
