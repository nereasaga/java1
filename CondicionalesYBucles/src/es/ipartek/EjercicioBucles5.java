package es.ipartek;

public class EjercicioBucles5 {
    public static void main(String[] args) {

        /*
        App debe mostrar todas las tablas de multiplicar del 1 al 10 formando una tabla

        1   2   3   4   5   6   7   8   9   10
        2   4   6   8  10  12  14  16  18  20
         */

        for (int fila = 1 ; fila <= 10 ; fila++) {
            // Se ejecuta tantas veces como indique el bucle externo
            for (int multi = 1 ; multi <= 10 ; multi++) {
                System.out.printf("%-5d", fila * multi );
            }
            System.out.println();
        }

    }
}
