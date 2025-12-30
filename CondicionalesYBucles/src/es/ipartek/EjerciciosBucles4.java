package es.ipartek;

public class EjerciciosBucles4 {

    public static void main(String[] args) {

        // Hacer una aplicacion que muestre los valores del 1 al 10
        // 1 2 3 4 5 6 7 8 9 10
        // Debe hacerlo 3 veces
        int contador;
        // 1º FOR
        for ( contador = 1; contador <= 10; contador++) {
            System.out.printf("%-5d", contador);
        }
        System.out.println();


        // 2º WHILE
        contador = 1;
        while( contador <= 10) {
            // Notacion postfija -> primero asigna y luego incrementa.
            System.out.printf("%-5d", contador++);
        }
        System.out.println();
        // 3º DO WHILE
        contador = 1;
        do {
            System.out.printf("%-5d", contador);
            contador++;
        } while ( contador <= 10 );


    }
}
