package es.ipartek;

import java.util.Arrays;

public class BucleForIn {
    public static void main(String[] args) {

        // FOR para recorrer estructuras de datos
        String valores = "10 20 30 40 50 60 70";
        String[] partes = valores.split("\\s");
        System.out.println(Arrays.toString(partes));

//        Recorrer la estructura de datos por posición
        for ( int indice = 0 ; indice < partes.length ; indice++) {
            System.out.printf("En posición %d está la cadena %s \n", indice, partes[indice]);
        }

//        Recorrer la estructura de datos ( array ) valor a valor
        for ( String valor : partes ) {
            System.out.println(valor);
        }

    }
}
