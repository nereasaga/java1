package es.ipartek;

import es.ipartek.ejercicioPolimorfismo.Biblioteca;

public class App {
    public static void main(String[] args) {

        Persona p1 = new Persona("12345678X", "Pedro");
        Persona p2 = new Persona("12345678X", "Pedro");

        System.out.println(p1);
        System.out.println(p1.equals(p2));
        System.out.println(p1.hashCode());
        System.out.println(p1.toString());

        System.out.println(p2);
        System.out.println(p2.equals(p1));
        System.out.println(p2.hashCode());
        System.out.println(p2.toString());



    }
}
