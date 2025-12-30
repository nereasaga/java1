package es.ipartek.ejemplos;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class AppTreeSet {
    public static void main(String[] args) {
        // Almacena los valores según su criterio de ordenación (Strings por orden alfabético, xej)
        Set<String> nombres = new TreeSet<>();
        nombres.add("Ramón");
        nombres.add("Luis");
        nombres.add("Elena");       // Repetido
        nombres.add("Victor");
        nombres.add("Ana");
        nombres.add("Elena");       // Repetido

        nombres.forEach(System.out::println);
        // ALmacena las personas según la implementación de Comparable
        // Set<Persona> personas = new TreeSet<>();
        // Almacena las personas según la implementación de Comparable pero en orden inverso
        // Set<Persona> personas = new TreeSet<>(Comparator.reverseOrder());
        // ALmacena las personas según el comparador indicado - por edad
        // Set<Persona> personas = new TreeSet<>((o1, o2) -> Integer.compare(o1.getEdad(), o2.getEdad()));
        Set<Persona> personas = new TreeSet<>(Comparator.comparingInt(Persona::getEdad));
        personas.add(new Persona("Pepe", 20, 1.80f));
        personas.add(new Persona("Pepa", 25, 1.70f));
        personas.add(new Persona("Pepi", 30, 1.60f));
        personas.add(new Persona("Pepi", 30, 1.60f));
        personas.forEach(System.out::println);


    }
}
