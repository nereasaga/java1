package es.ipartek;

import java.time.LocalDate;
import java.util.function.*;

public class AppEjemploFuncionales {

    // INTERFAZ FUNCTION
    /*
    Function<Double, Double> valor;
    public interface Function<T, R> {
        R apply(T t);
    }
    */
    public static double calcularIVA(double valor) {
        return valor* 0.16;
    }
    public static Function<Double, Double> calcularIVAFuncional = valor -> valor * 0.16;

    // INTERFAZ BIFUNCTION
    /*
    BiFunction<Double, Double, Double> valor;
    public interface BiFunction<T, U, R> {
        R apply(T t, U u);
    }
    */
    public static double calcularIVA(double valor, double tasa) {
        return valor * (tasa/100.0f);
    }
    public static BiFunction<Double, Double, Double> calcularIVAFuncional2 = (valor, tasa) -> valor * (tasa/100.0);


    // INTERFAZ PREDICATE
    /*
    public interface Predicate<T> {
        boolean test(T t);
    }
    */
    public static boolean esMayorEdad (int edad) {
        return edad >= 18;
    }
    public static Predicate<Integer> esMayorEdadFuncional = edad -> edad >= 18;

    // INTERFAZ CONSUMIDOR
    /*
    public interface Consumer<T> {
        void accept(T t);
    }
     */
    public static void mostrar(String nombre) {
        System.out.println(nombre.trim().toUpperCase());
    }
    public static Consumer<String> mostrarFuncional = nombre -> System.out.println(nombre.trim().toUpperCase());

    // public static Consumer<String> mostrarFuncional2 = nombre -> System.out.println(nombre);
    public static Consumer<String> mostrarFuncional2 = System.out::println;

    // INTERFAZ BICONSUMER
    /*
    public interface BiConsumer<T, U> {
        void accept(T t, U u);
    }
     */
    public static void mostrarNombreEdad(String nombre, int edad) {
        System.out.printf("%s tiene %d años\n", nombre, edad);
    }
    public static BiConsumer<String, Integer> mostrarNombreEdadFuncional = (nombre, edad) ->
            System.out.printf("%s tiene %d años\n", nombre, edad);

    // INTERFAZ SUPPLIER
    /*
    public interface Supplier<T> {
        T get();
    }
     */
    public static LocalDate getFechaHoy() {
        return LocalDate.now();
    }
    // Supplier<LocalDate> getFechaHoyFuncional = () -> LocalDate.now();
    public static Supplier<LocalDate> getFechaHoyFuncional = LocalDate::now;


    public static void main(String[] args) {
        // Double resultado = calcularIVA(100.0);
        Double resultado = calcularIVAFuncional.apply(100.0);
        System.out.println(resultado);
        // resultado = calcularIVA(100.0, 16.0);
        resultado = calcularIVAFuncional2.apply(100.0, 16.0);

        int edad = 20;
        boolean esMayor = esMayorEdad(edad);
        System.out.println(esMayor);
        esMayor = esMayorEdadFuncional.test(edad);
        System.out.println(esMayor);

        String nombre = "Nerea";
        mostrar(nombre);
        mostrarFuncional.accept(nombre);

        mostrarNombreEdad(nombre, edad);
        mostrarNombreEdadFuncional.accept(nombre, edad);

        LocalDate fechaHoy = getFechaHoy();
        System.out.println(fechaHoy);
        LocalDate fechaHoyFuncional = getFechaHoyFuncional.get();
        System.out.println(fechaHoyFuncional);

    }
}
