package es.ipartek.ejercicioEstaticos1;

import java.util.Scanner;

public class ConsoleHelper {

    public static int pedirEntero(String mensaje) {
        Scanner scr = new Scanner(System.in);
        int respuesta = 0;
        boolean ok = false;
        do {
            try {
                System.out.println(mensaje);
                respuesta = Integer.parseInt(scr.nextLine());
                ok = true;
            } catch (NumberFormatException e) {
                System.out.println("Indica un número válido.");
            }
        } while (!ok);
        return respuesta;
    }

    public static int pedirEntero(String mensaje, int min, int max) {
        Scanner scr = new Scanner(System.in);
        int respuesta = 0;
        boolean ok = false;
        do {
            try {
                System.out.println(mensaje + " (entre " + min + " y " + max + ")");
                respuesta = Integer.parseInt(scr.nextLine());
                if (respuesta >= min && respuesta <= max) {
                    ok = true;
                } else {
                    System.out.println("El número debe estar entre " + min + " y " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Indica un número válido.");
            }
        } while (!ok);
        return respuesta;
    }

    public static float pedirDecimal(String mensaje) {
        Scanner scr = new Scanner(System.in);
        float respuesta = 0;
        boolean ok = false;
        do {
            try {
                System.out.println(mensaje);
                respuesta = Float.parseFloat(scr.nextLine());
                ok = true;
            } catch (NumberFormatException e) {
                System.out.println("Indica un número decimal válido.");
            }
        } while (!ok);
        return respuesta;
    }

    public static String pedirCadena(String mensaje) {
        Scanner scr = new Scanner(System.in);
        String respuesta = "";
        boolean ok = false;
        do {
            System.out.println(mensaje);
            respuesta = scr.nextLine();
            if (!respuesta.trim().isEmpty()) {
                ok = true;
            } else {
                System.out.println("La cadena no puede estar vacía.");
            }
        } while (!ok);
        return respuesta;
    }

    public static boolean pedirBoolean(String mensaje) {
        Scanner scr = new Scanner(System.in);
        String respuesta;
        boolean ok = false;
        boolean resultado = false;
        do {
            System.out.println(mensaje + " (s/n):");
            respuesta = scr.nextLine().trim().toLowerCase();
            if (respuesta.equals("s")) {
                resultado = true;
                ok = true;
            } else if (respuesta.equals("n")) {
                resultado = false;
                ok = true;
            } else {
                System.out.println("Responde con 's' o 'n'.");
            }
        } while (!ok);
        return resultado;
    }

}
