package es.ipartek;

public class EjerciciosBucles5 {

    // La aplicacion debe mostrar todas las tablas de multiplicar del 1 al 10 formando una tabla

    /*
    1   2   3   4   5   6   7   8   9  10
    2   4   6   8  10  12  14  16  18  20
    */

    public static void main(String[] args) {

        // Tabla
        for( int tabla = 1; tabla <= 10 ; tabla++ ) {
            // Valor ( Anidado se ejecuta tantas veces como indique el bucle externo ).
            for (int valor = 1; valor <= 10; valor++) {
                System.out.printf("%5d", tabla * valor );
            }
            System.out.println();
        }
    }
}
