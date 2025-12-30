package es.ipartek.ejemplos.arraylist;

import es.ipartek.ejemplos.modelo.Persona;

import java.util.*;
import java.util.function.Consumer;

public class App {
    public static void main(String[] args) {

        List<Persona> personas = new ArrayList<>();

        // Agregar valores (ADD) -> Añade valores a la cola de la lista
        personas.add(new Persona("Nerea", 1.61f, 33));
        personas.add(new Persona("Leire", 1.62f, 40));
        personas.add(new Persona("Xarles", 1.85f, 46));
        // Inserta valores en una posición desplazando a la dcha el resto
        personas.add(1, new Persona("Carmen", 1.60f, 69));

        // RECORRIDO
        for (Persona p : personas) {
            System.out.println(p);
        }
        // Método forEach (objeto anónimo)
        personas.forEach(new Consumer<Persona>() {
            @Override
            public void accept(Persona persona) {
                System.out.println(persona);
            }
        });
        // Método forEach (expresión lambda)
        personas.forEach(p -> System.out.println(p));
        // Método forEach (forma simplificada de expresión lambda)
        personas.forEach(System.out::println);

        // ORDENAR una lista -> Collections.sort o List.sort
        System.out.println("Ordenado por Comparable");
        Collections.sort(personas);
        personas.forEach(System.out::println);

        System.out.println("Ordenado por Comparable a la inversa");
        Collections.sort(personas, Comparator.reverseOrder());
        personas.forEach(System.out::println);

        System.out.println("Ordenado por Comparator de edad");
//        Collections.sort(personas, new Comparator<Persona>() {
//            @Override
//            public int compare(Persona o1, Persona o2) {
//                return Integer.compare(o1.getEdad(), o2.getEdad());
//            }
//        });
        personas.sort((p1, p2) -> Integer.compare(p1.getEdad(), p2.getEdad()));
        personas.forEach(System.out::println);

        // OBTENCIÓN DE TAMAÑO
        int longitudLista = personas.size();
        // si está vacía
        boolean listaVacia = personas.isEmpty();

        // OBTENCIÓN DE VALORES
        Persona p = personas.get(0);       // Retorna la primera persona
        p = personas.getFirst();
        p = personas.get(personas.size()-1);        // Retorna la última persona
        p = personas.getLast();

        // SUPLANTACIÓN
        personas.set(0, new Persona("Javi", 1.72f, 71));

        // COMPROBACIÓN DE EXISTENCIA - BÚSQUEDA
        Persona pBuscada = new Persona("Javi", 1.72f, 71);
        boolean estaContenido = personas.contains(pBuscada);
        int posicion = personas.indexOf(pBuscada);  // Retorna posición de primera aparición
        int ultimaPos = personas.lastIndexOf(pBuscada); // Retorna posición de última aparición
        System.out.println(estaContenido);
        System.out.println(posicion);

        // ELIMINACIÓN
        personas.remove(pBuscada);
        personas.remove(1);

        // CONVERSIONES (lista -> array)
        Persona[] array = personas.toArray(new Persona[0]);      // Array de referencias a los objetos
        // array -> lista
        Persona[] personasArray = new Persona[] {
                new Persona("Pepe", 1.70f, 20),
                new Persona("Pepa", 1.60f, 32),
        };
        List<Persona> lista = Arrays.asList(personasArray);

    }
}
