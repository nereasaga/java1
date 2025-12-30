package es.ipartek.ejemplos.iteradores;

import java.util.*;

public class App {
    public static void main(String[] args) {

        List<String> nombres = new ArrayList<>(Arrays.asList("Ana", "Pedro", "Pepe", "Pepa"));
        // Iterador para recorrer o movernos por los valores de la lista
        ListIterator<String> iterador = nombres.listIterator();

        System.out.println("Hacia delante");
        while (iterador.hasNext()) {
            System.out.println(iterador.next());
        }
        System.out.println("Hacia atrás");
        while (iterador.hasPrevious()) {
            System.out.println(iterador.previous());
        }
        // Añadir valor y avanzar
        System.out.println("Add");
        iterador.add("María");
        iterador.previous();
        System.out.println(iterador.next());
        // Modifica valor en el que estamos, next retorna el siguiente
        System.out.println("Set");
        iterador.set("Luis");
        iterador.previous();
        System.out.println(iterador.next());
        // Eliminar el valor en el que estamos posicionados
        System.out.println("Remove");
        iterador.remove();
        System.out.println(iterador.next());


        // Iterator - Solo avanza
        Iterator<String> iterador2 = nombres.iterator();


    }
}
