package es.ipartek;

import java.util.Arrays;

public class Funciones {

    // Sintaxis de métodos Java
    // Tipo de retorno   Identificador   (tipo parámetro1, tipo parámetro2...)
    public static void saludar(String nombre) {

        System.out.printf("Hola %s\n", nombre);
    }

    public static void saludar(String nombre, int edad) {
        System.out.printf("Hola %s, tienes %d años\n", nombre, edad);
    }

    public static int sumar(int a, int b) {
        int resultado = a + b;
        return resultado;
    }

    public static void foo(int a) {
        System.out.println("Dentro método recibe: " + a);
        a = 20;
        System.out.println("Dentro método modificado: " + a);
    }

    public static void foo(int[] a) {
        System.out.println("Dentro método recibe: " + Arrays.toString(a));
        a[0] = 20;
        System.out.println("Dentro método modificado: " + Arrays.toString(a));
    }

    public static void foo(String a) {
        System.out.println("Dentro método recibe: " + a);
        a = "sdfgjlkhgdsg";
        System.out.println("Dentro método modificado: " + a);
    }




    public static void main(String[] args) {
        // Métodos sin retorno
        saludar("Nerea");
        saludar("Nerea", 33);
        // Métodos con retorno
        int resultado = sumar(1, 3);
        System.out.println(resultado);
        int a = 100;
        foo(a);
        System.out.println(a);

        int[] ar = {10, 20, 30};
        System.out.println("Antes de foo "+ Arrays.toString(ar));
        foo(ar);
        System.out.println("Después de foo "+ Arrays.toString(ar));

        String as = "Hola";
        System.out.println("Antes de foo" + as);
        foo(as);
        System.out.println("Después de foo: " + as);
    }
}
