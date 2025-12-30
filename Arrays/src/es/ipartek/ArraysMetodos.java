package es.ipartek;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ArraysMetodos {
    public static void main(String[] args) {

        // Instancia un array de 10 valores a 0
        int[] valores = new int[10];
        // Recién instanciado
        System.out.println(Arrays.toString(valores));
        Arrays.fill(valores, 1);
        // Tras rellenar
        System.out.println(Arrays.toString(valores));

        String[] palabras = new String[10];
        System.out.println(Arrays.toString(palabras));
        Arrays.fill(palabras, "_");
        System.out.println(Arrays.toString(palabras));

        // No copia un array (Dos referencias al mismo array)
        int[] values = {10, 20, 30, 40, 50};
        int[] values2 = values;
        values[0] = 1000;
        System.out.println(Arrays.toString(values));
        System.out.println(Arrays.toString(values2));

        // Copiar arrays
        // clone() -> copia en 2º array todos los valores del 1º
        System.out.println("clone()");
        values2 = values.clone();
        values[0] = 50;
        System.out.println(Arrays.toString(values));
        System.out.println(Arrays.toString(values2));

        // Arrays.copyOf() -> Copia los n primeros valores del array original
        System.out.println("copyOf()");
        values2 = Arrays.copyOf(values, 10);
        System.out.println(Arrays.toString(values));
        System.out.println(Arrays.toString(values2));

        // Arrays.copyOfRange() -> copiar los valores de pos X a pos Y de array original (en ej. 1 a 3)
        System.out.println("copyOfRange()");
        values2 = Arrays.copyOfRange(values, 1, 4);
        System.out.println(Arrays.toString(values));
        System.out.println(Arrays.toString(values2));

        // Comparar Arrays
        int[] a = new int[] {1, 2, 3, 4, 5}; // var a en stack apuntando a referencia X en heap
        int[] b = new int[] {1, 2, 3, 4, 5}; // var b en stack apuntando a referencia Y en heap
        int[] c = a;                        // var c en stack apuntando a referencia X en heap

        // Compara referencias pero no valores
        if (a == b) {
            System.out.println("Son iguales");
        } else {
            System.out.println("Son distintos");
        }
        // Compara arrays por sus valores (considera orden, valores, longitud)
        if (Arrays.equals(a, b)) {
            System.out.println("Son iguales");
        } else {
            System.out.println("Son distintos");
        }

        // Ordenar arrays
        String[] nombres = {"Ana", "María", "Luisa", "Fernando"};
        System.out.println(Arrays.toString(nombres));
        Arrays.sort(nombres);
        System.out.println(Arrays.toString(nombres));

        int[] valores3 = {10, 5, 2, 6};
        System.out.println(Arrays.toString(valores3));
        Arrays.sort(valores3);
        System.out.println(Arrays.toString(valores3));

        // Búsqueda (requiere que esté ordenado)
        int[] numeros = {23, 4, 35, 72, 12, 34};
        Arrays.sort(numeros);
        int indice = Arrays.binarySearch(numeros, 72);
        int indice2 = Arrays.binarySearch(numeros, 5);
        System.out.println(indice);
        System.out.println(indice2);

    }
}
