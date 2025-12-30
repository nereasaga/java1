package es.ipartek;

import java.util.Scanner;

public class EjercicioCadena1 {

    public static void main(String[] args) {

        // Solicitar al usuario su DNI "12345678X", y muestre el numero y la letra por separado
        Scanner scr = new Scanner(System.in);

        // Solicitamos DMI
        System.out.println("Indica tu DNI");
        String dni = scr.nextLine();

        // Comprobando que DNI cumple con la expresion regular [0-9]{8}[A-Z]
        if (dni.matches("[0-9]{8}[A-Z]") == true ) {
            // Obtenido el numero y la letra
            String numero = dni.substring(0, dni.length() - 1);
            int cifra = Integer.parseInt(numero);
            char letra = dni.charAt(dni.length() - 1);

            // Calcular la letra
            String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
            // Modulo del valor del DNI entre 23 -> 0 - 22
            int modulo = cifra % 23;
            // Obtener letra esperada
            char letra_ok = letras.charAt(modulo);
            System.out.println("Letra esperada: " + letra_ok);

            // Comparamos letra indicada y esperada
            boolean checkLetras = letra == letra_ok;

            // Mostramos mensaje
            String mensaje = (checkLetras) ? "EL DNI ES VALIDO" : "EL DNI NO ES VALIDO";
            System.out.println(mensaje);

        } else {
            // SINO
            System.out.println("El dni no tiene el formato adecuado");
        }
    }
}

