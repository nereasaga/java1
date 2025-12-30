package es.ipartek;

import java.util.Scanner;

public class AplicacionPropagacion {

    public static int pedirValor( String mensaje) {
        do {
            try {
                Scanner scr = new Scanner(System.in);
                System.out.println(mensaje);
                return Integer.parseInt(scr.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Valor no válido");
            }
        } while (true);

    }

    public static int pedirEdad() throws Exception {
        int edad = pedirValor("Indica tu edad");
        if (edad < 0 || edad > 100) {
            throw new Exception("Edad inválida. Valor fuera de rango");
        } else {
            return edad;
        }
    }

    public static void main(String[] args) {
//       try {
        int edadUsuario;
        boolean ok;
        do {
            try {
                edadUsuario = pedirEdad();
                ok = true;
            } catch (Exception e) {
                ok = false;
                System.out.println(e.getMessage());
            }
        } while (!ok);


        // System.out.println("Tu edad es: " + edadUsuario);
//       } catch (NumberFormatException e) {
//           System.out.println("Valor no válido");
//       }
//
    }
}