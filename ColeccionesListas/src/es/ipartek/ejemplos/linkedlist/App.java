package es.ipartek.ejemplos.linkedlist;

import java.util.LinkedList;

public class App {
    public static void main(String[] args) {

        LinkedList<String> lista = new LinkedList<>();

        // INSERCIÓN
        lista.addFirst("1");
        lista.addFirst("2");
        lista.addLast("3");
        lista.addLast("4");
        System.out.println("Toda la lista");
        lista.forEach(System.out::println);

        // OBTENER
        System.out.println("Obtencion");
        String primero = lista.getFirst();
        System.out.println(primero);
        String ultimo = lista.getLast();
        System.out.println(ultimo);

        // ELIMINACIÓN
        System.out.println("Eliminar 1. y último");
        ultimo = lista.removeLast();        // Se elimina pero se puede recoger
        primero = lista.removeFirst();
        System.out.println(primero);
        System.out.println(ultimo);
        System.out.println("Lista tras eliminar");
        lista.forEach(System.out::println);

        // PEEKFIRST / PEEKLAST
        String primero2 = lista.peekFirst();        // Devuelve primero sin eliminarlo
        String ultimo2 = lista.peekLast();

        // POLLFIRST / POLLLAST - Devuelven y eliminan
        String primero3 = lista.pollFirst();
        String ultimo3 = lista.pollLast();

        // POP retorna y elimina el primer valor
        String primero4 = lista.pop();


    }
}
