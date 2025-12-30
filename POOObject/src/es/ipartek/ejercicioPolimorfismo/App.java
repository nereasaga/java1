package es.ipartek.ejercicioPolimorfismo;

public class App {
    public static void main(String[] args) {

        Libro l1 = new Libro("1234", "Pepe", "Me voy de fiesta");
        LibroDigital l2 = new LibroDigital("1234", "Pedro", "No sé dónde estoy", 2);
        Libro l3 = new Libro("1234", "Pepe", "Me voy de fiesta");
        Libro l4 = new Libro("1264", "Pepe", "No me voy de fiesta");

        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l1.equals(l2));

        Biblioteca biblioteca = new Biblioteca();
        System.out.println(biblioteca.agregarLibro(l1));
        System.out.println(biblioteca.agregarLibro(l2));
        System.out.println(biblioteca.agregarLibro(l4));
        System.out.println(biblioteca.obtenerListado());
        biblioteca.retirarLibro(l4);
        System.out.println(biblioteca.obtenerListado());

    }
}
