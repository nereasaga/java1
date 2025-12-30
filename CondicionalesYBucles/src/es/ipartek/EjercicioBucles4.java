package es.ipartek;

public class EjercicioBucles4 {
    public static void main(String[] args) {
        /*
        Hacer una app que muestre los valores del 1 al 10
        1 2 3 4 5 6 7 8 9 10
        Debe hacerlo 3 veces
        1º FOR
        2º WHILE
        3º DO WHILE
         */

        for (int count = 1 ; count <= 10 ; count++) {
            System.out.printf("%d ", count);
        }
        System.out.printf("\n");

        int count = 1;
        while (count <= 10) {
            System.out.printf("%d ", count);
            count++;
        }
        System.out.printf("\n");

        count = 1;
        do {
            // Notación postfija -> primero asigna, después incrementa
            System.out.printf("%d ", count++);
        } while (count <= 10);
        System.out.printf("\n");

    }
}
