package es.ipartek.ejemplos;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class AppHashSet {
    public static void main(String[] args) {
        // Instanciar HashSet
        Set<Persona> conjunto = new HashSet<>();
        // Añadir valores
        conjunto.add(new Persona("Pepe", 20, 1.80f));
        conjunto.add(new Persona("Pepa", 25, 1.70f));
        conjunto.add(new Persona("Pepi", 30, 1.60f));
        conjunto.add(new Persona("Pepi", 30, 1.60f));

        // Recorrido 1
        /*for (Persona p : conjunto) {
            System.out.println(p);
        }*/
        // Recorrido 2 - Salen desordenados
        conjunto.forEach(System.out::println);

        // Unión entre dos conjuntos
        Set<String> c1 = new HashSet<>(Arrays.asList("Ana", "Luis", "Pedro", "Marta"));
        Set<String> c2 = new HashSet<>(Arrays.asList("Marta", "Sofía", "Pedro", "Carlos"));
        Set<String> union = new HashSet<>(c1);
        union.addAll(c2);
        System.out.println("Unión");
        union.forEach(System.out::println);

        // Intersección - creación de conjunto con aquellos valores presentes en los dos conjuntos
        Set<String> interseccion = new HashSet<>(c1);
        interseccion.retainAll(c2);
        System.out.println("Intersección");
        interseccion.forEach(System.out::println);

        // Diferencia - quitar de conjunto A aquellos valores presentes en conjunto B
        Set<String> diferencia = new HashSet<>(c1);
        diferencia.removeAll(c2);
        System.out.println("Diferencia");
        diferencia.forEach(System.out::println);


    }
}
