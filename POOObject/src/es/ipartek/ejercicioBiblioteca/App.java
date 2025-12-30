package es.ipartek.ejercicioBiblioteca;

import com.sun.source.tree.NewArrayTree;

public class App {

    public static void main(String[] args) {

        /*
        Libro l1 = new Libro("1234", "Josua", "Me voy de fiesta");
        Libro l2 = new Libro("1458", "Josua", "Me voy de fiesta");

        Biblioteca biblioteca = new Biblioteca();
        System.out.println(biblioteca.agregarLibro(l1));
        System.out.println(biblioteca.agregarLibro(l2));


        Libro l3 = new Libro("1234", "Josua", "Me voy de fiesta");
        biblioteca.retirarLibro(l3);

        System.out.println(biblioteca.obtenerListado());
         */


        Libro l1 = new Libro("1234", "Josua", "Me voy de fiesta");
        Libro l2 = new Libro("1234", "Josua", "Me voy de fiesta");
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.agregarLibro(l1);
        biblioteca.agregarLibro(l2);
        System.out.println(biblioteca.obtenerListado());



    }

}
