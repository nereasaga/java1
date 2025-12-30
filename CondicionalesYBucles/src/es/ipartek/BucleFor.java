package es.ipartek;

public class BucleFor {
    public static void main(String[] args) {
        // Bucle que se repite 10 veces (contador 0 - 9)
        for ( int contador = 0 ; contador < 10 ; contador++ ) {
            System.out.println("Hola " + contador);
        }
        // Se repite 10 veces -> contador 0 -90 de 10 en 10
        for (int contador = 0 ; contador < 100 ; contador += 10) {
            System.out.println("Hola " + contador);
        }

        for ( int contador = 10 ; contador >= 0 ; contador-- ) {
            System.out.println(contador);
        }



    }
}
