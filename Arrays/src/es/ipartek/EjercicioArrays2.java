package es.ipartek;

import java.util.Arrays;

public class EjercicioArrays2 {
    public static void main(String[] args) {
        /* Crea una aplicación que dado un array de cadenas con nombres de personas, muestre:

Los nombres de las personas ordenadas alfabéticamente de la A a la Z
Los nombres de las personas ordenadas de la Z a la A
         */

        String[] nombres = {"Pepe", "María", "Nerea", "Claudia", "Vlad", "Leire"};
        String[] nombresCopia = nombres.clone();
        String[] nombresReves = new String [6];

        Arrays.sort(nombresCopia);
        System.out.println(Arrays.toString(nombresCopia));
        int indice2 = 0;

        for (int i = 5 ; i >= 0 ; i--) {
            nombresReves[indice2] = nombresCopia[i];
            System.out.printf(" %s", nombresCopia[i]);
            indice2++;
        }
        System.out.println();
        System.out.println(Arrays.toString(nombresReves));

        /*
        nombresReves = nombres.clone();
        Arrays.sort(nombresReves, Collections.reverseOrder());
        Arrays.sort(nombres, (a, b) -> a.compareTo(b));
         */
    }
}
