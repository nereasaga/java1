package es.ipartek;

import java.util.Scanner;

public class EjercicioCondicionales6 {
    public static void main(String[] args) {
        /* Crea una aplicación para validar la seguridad de una contraseña.
        Para ello la aplicación debe solicitar una contraseña y validar las siguientes restricciones:

Tiene 8 caracteres
La primera letra es mayúscula
La última letra es un dígito.
Contiene un carácter #, $, *
No contiene espacios en blanco
Si la cadena indicada por el usuario cumple todas las restricciones debe mostrarse
un mensaje indicando que es válida, en caso contrario deben indicarse las restricciones fallidas.
         */

        String pass;
        boolean is8;
        boolean hasUpperCase;
        char first;
        boolean hasNumber;
        char last;
        boolean hasSpecialChar;
        boolean hasNoSpaceKey;

        Scanner scr = new Scanner(System.in);
        System.out.println("Introduce una contraseña");
        pass = scr.nextLine();
        // first = pass.charAt(0);
        // last = pass.charAt(pass.length() -1);


        is8 = pass.length() == 8 ;
        hasUpperCase = pass.length() > 0 && Character.isUpperCase(pass.charAt(0));
        hasNumber = pass.length() > 0 && Character.isDigit(pass.charAt(pass.length() -1));
        hasSpecialChar = (pass.contains("#") || pass.contains("*") || pass.contains("$"));
        hasNoSpaceKey = !pass.contains(" ");

        if (is8 && hasUpperCase && hasNumber && hasSpecialChar && hasNoSpaceKey) {
            System.out.println("Contraseña válida");
        } else {
            System.out.println("Contraseña no válida");
            if (!is8) System.out.println("No contiene 8 caracteres.");
            if (!hasUpperCase) System.out.println("La primera letra no es mayúscula.");
            if (!hasNumber) System.out.println("El último carácter no es un dígito");
            if (!hasSpecialChar) System.out.println("No contiene un carácter especial.");
            if (!hasNoSpaceKey) System.out.println("Contiene espacios.");
        }

    }
}
