package es.ipartek;

import java.util.Scanner;

public class BuclesDoWhile {
    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        final String PASS = "Ipartek";
        String clave;

        // BUCLE INDETERMINADO DE 1 - n
        do {
            System.out.println("Indica la clave");
            clave = scr.nextLine();
            if (clave.equals(PASS)) continue;
            System.out.println("Verifico clave");

            // if (clave.equals("0000")) break;

            // Mientras la clave es distinta a PASS
        } while (!clave.equals(PASS) && !clave.equals("0000"));
        // Al menos una variable de condición tiene que cambiar para que no haya un bucle infinito
        // Sale -> clave igual a PASS
        System.out.println("Ok");

    }
}
