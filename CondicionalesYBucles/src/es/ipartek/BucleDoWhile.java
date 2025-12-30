package es.ipartek;

import java.util.Scanner;

public class BucleDoWhile {

    public static void main(String[] args) {

        Scanner scr = new Scanner(System.in);
        final String PASS = "Ipartek";
        String clave;
        // BUCLE INDETERMINADO DE 1 - n
        do {
            System.out.println("Indica la clave");
            clave = scr.nextLine();

            if ( !clave.equals(PASS)) {
                System.out.println("Verifico clave");
            }
            // Mientras la clave es distinta de la contraseña
        } while ( !clave.equals(PASS) && !clave.equals("0000") );
        // Sale -> Cuando la clave = contraseña
        System.out.println("Ok");
    }
}
