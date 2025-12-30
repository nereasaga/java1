package es.ipartek.ejemplos;

import java.util.LinkedHashSet;
import java.util.Set;

public class AppLinkedHashSet {
    public static void main(String[] args) {
        // Almacena los valores sin repeticiones pero manteniedno el orden de inserción
        Set<String> nombres = new LinkedHashSet<>();
        nombres.add("Ramón");
        nombres.add("Luis");
        nombres.add("Elena");       // Repetido
        nombres.add("Victor");
        nombres.add("Ana");
        nombres.add("Elena");       // Repetido

        nombres.forEach(System.out::println);

    }
}
