package es.ipartek;

import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class App {

    public static void main(String[] args) {

        List<Persona> personas = new ArrayList<>();
        personas.add(new Persona("Valeria", "Montes", 23, "Bilbao"));
        personas.add(new Persona("Ignacio", "Herrera", 17, "Madrid"));
        personas.add(new Persona("Camila", "Rios", 16, "Madrid"));
        personas.add(new Persona("Daniel", "Villalobos", 22, "Bilbao"));
        personas.add(new Persona("Mariana", "Duarte", 19, "Madrid"));
        personas.add(new Persona("David", "Cordero", 17, "Barcelona"));
        personas.add(new Persona("Sofia", "Lozano", 20, "Bilbao"));
        personas.add(new Persona("Ricardo", "Fuentes", 16, "Barcelona"));
        personas.add(new Persona("Paula", "Navarro", 19, "Barcelona"));
        personas.add(new Persona("Diego", "Salazar", 18, "Bilbao"));
        personas.add(new Persona("Lucia", "Campos", 21, "Bilbao"));
        personas.add(new Persona("Javier", "Molina", 23, "Madrid"));
        personas.add(new Persona("Diego", "Salazar", 18, "Bilbao"));

        // Obtención de datos (flujo de datos)
        // personas.stream();
        // OPERACIONES INTERMEDIAS
        // Filter
        System.out.println();
        System.out.println("Personas mayores de edad");
        personas.stream()
                .filter(p -> p.getEdad() >= 18)     // Operación intermedia
                .forEach(System.out::println);              // Operación final
        // Obtener aquellas personas mayores de edad y cuyo nombre empiece por "D"
        System.out.println();
        System.out.println("Personas mayores de edad cuyo nombre empieza por \"D\"");
        personas.stream()
                .filter(p -> p.getEdad() >= 18)
                .filter(p -> p.getNombre().startsWith("D"))
                .forEach(System.out::println);
        // Distinct - elimina los duplicados
        System.out.println();
        System.out.println("Personas mayores de edad cuyo nombre empieza por \"D\" eliminando repeticiones");
        personas.stream()
                .distinct()
                .filter(p -> p.getEdad() >= 18)
                .filter(p -> p.getNombre().startsWith("D"))
                .forEach(System.out::println);
        // Map - transformación de datos
        System.out.println("Mostrar solo los nombres y apellidos de gente cuyo nombre empieza por \"D\"");
        // Filtrado después
        System.out.println();
        personas.stream()
                .distinct()
                .map(p -> p.getNombre().concat(" ").concat(p.getApellido()))
                .filter(s -> s.startsWith("D"))
                .forEach(System.out::println);
        // Filtrado antes
        System.out.println();
        personas.stream()
                .distinct()
                .filter(p -> p.getNombre().startsWith("D"))
                .map(p -> p.getNombre().concat(" ").concat(p.getApellido()))
                .forEach(System.out::println);

        System.out.println();
        System.out.println("Mostrar las edades de todas las personas");
        // Strean <Integer>
        personas.stream()
                .distinct()
                .map(Persona::getEdad)
                .forEach(System.out::println);
        System.out.println();
        System.out.println("Obtener las edades de todas las personas");
        List<Integer> listaEdad = personas.stream()
                .distinct()
                .map(Persona::getEdad)
                .toList();          // Obtener una lista de todad las edades
        System.out.println("tolist");
        System.out.println(listaEdad);

        // IntStream
        int[] arrayEdad = personas.stream()
                .distinct()
                .mapToInt(Persona::getEdad)
                .toArray();             // Obtener array de tipos primitivos


        // Flatmap - combinar streams - aplanar estructuras de datos de múltiples niveles en un solo nivel
        System.out.println();
        System.out.println("FLATMAP -> obtener todas las personas");
        List<Persona> grupo1 = new ArrayList<>();
        grupo1.add(new Persona("Valeria", "Montes", 23, "Bilbao"));
        grupo1.add(new Persona("Ignacio", "Herrera", 17, "Madrid"));
        grupo1.add(new Persona("Camila", "Rios", 16, "Madrid"));

        List<Persona> grupo2 = new ArrayList<>();
        grupo2.add(new Persona("Lucia", "Campos", 21, "Bilbao"));
        grupo2.add(new Persona("Javier", "Molina", 23, "Madrid"));
        grupo2.add(new Persona("Diego", "Salazar", 18, "Bilbao"));

        List<List<Persona>> grupos = new ArrayList<>();
        grupos.add(grupo1);
        grupos.add(grupo2);

        List<Persona> todos = grupos.stream()
                // .flatMap(l -> l.stream())
                .flatMap(Collection::stream)
                .toList();
        System.out.println("Todos:");
        todos.forEach(System.out::println);

        // Sorted - Ordena los valores del stream
        // Obtener un listado de las personas ordenadas por edad
        System.out.println();
        System.out.println("Mostrar personas ordenadas por su criterio predeterminado");
        personas.stream()
                .distinct()
                .sorted()
                .forEach(System.out::println);

        System.out.println();
        System.out.println("Mostrar las personas ordenadas por criterio predeterminado a la inversa");
        personas.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);

        System.out.println();
        System.out.println("Mostrar nombres ordenados A-Z");
        personas.stream()
                .distinct()
                .map(Persona::getNombre)
                .sorted()
                .forEach(System.out::println);

        System.out.println();
        System.out.println("Mostrar nombres ordenados Z-A");
        personas.stream()
                .distinct()
                .map(Persona::getNombre)
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);

        System.out.println();
        System.out.println("Obtener listado de las personas ordenadas por su nombre");
        /*List<Persona> personasOrdenadasNombre =
                personas.stream()
                        .distinct()
                        .sorted((p1, p2) -> p1.getNombre().compareTo(p2.getNombre()))
                        .toList();
        personasOrdenadasNombre.forEach(System.out::println);*/

        List<Persona> personasOrdenadasNombre2 =
                personas.stream()
                        .distinct()
                        .sorted(Comparator.comparing(Persona::getNombre))
                        .toList();
        personasOrdenadasNombre2.forEach(System.out::println);

        // Paginación   (skip / limit)
        System.out.println("PAGINACIÓN");
        int numPag = personas.size() / 5;
        for (int pag = 0; pag <= numPag; pag++) {
            System.out.println("Página " + pag);
            personas.stream().skip(pag * 5).limit(5).forEach(System.out::println);
        }


        // OPERACIONES FINALES
        // OPERACIONES FINALES ESCALARES - devuelven un único resultado
        // Count -> retorna el num de elementos del flujo
        System.out.println("Obtener el num de personas mayores de edad");
        long numAdultos = personas.stream()
                .distinct()
                .filter(p -> p.getEdad() >= 18)
                .count();                   // No genera estructura de datos
        // Creación de nueva estructura - Menos óptimo si no nos interesan los datos en sí
        List<Persona> adultos = personas.stream().distinct().filter(p -> p.getEdad() >= 18).toList();
        long recuento = adultos.size();

        // OPERACIONES TERMINALES SOBRE FLUJOS PRIMITIVOS / SECUENCIAS NUMÉRICAS (IntStream, DoubleStream, FloatStream)
        // Max() / Min() - obtener valores máximos y mínimos
        // Sum - Calcula suma
        // Average - calcula la media
        System.out.println("Obtener la edad de la persona más vieja");
        OptionalInt edad = personas.stream().mapToInt(Persona::getEdad).max(); // min, sum, average

        edad.ifPresentOrElse(System.out::println, () -> System.out.println("No hay nadie registrado"));

        if (edad.isEmpty()) {
            System.out.println("no hay ninguna persona registrada");
        } else {
            System.out.println("La edad es: " + edad.getAsInt());
        }

        // OPERACIONES TERMINALES DOBRE FLUJOS NUMÉRICOS
        System.out.println("Obtener la persona más vieja");
        Persona mayor = personas.stream()
                .max(Comparator.comparing(Persona::getEdad))
                .orElse(null);

        // OPERADORES FINALES DE BÚSQUEDA
        // findFirst() -> devuelve el primer valor del flujo / stream
        // findAny() -> devuelve un valor cualquiera del flujo / stream

        System.out.println("Obtener la persona más joven");
        Persona p = personas.stream()
                .sorted()
                .findFirst().orElse(null);
        System.out.println(p);

        System.out.println("Una persona al azar");
        Persona p2 = personas.stream().findAny().orElse(null);
        System.out.println(p2);
        System.out.println();

        // OPERADORES DE COINCIDENCIA
        // allMatch -> retorna TRUE si todos los valores del flujo cumplen la condición dada
        boolean todosAdultos = personas.stream().allMatch(persona -> persona.getEdad() >= 18);
        System.out.println("Boolean allMatch mayor de edad: " + todosAdultos);
        // anyMatch -> retorna TRUE si al menos uno de los valores del flujo cumple la condición dada
        boolean algunAdulto = personas.stream().anyMatch(persona -> persona.getEdad() >= 18);
        System.out.println("Boolean anyMatch mayor de edad: " + algunAdulto);
        // noneMatch -> retorna TRUE si ninguno de los valores del flujo cumple la condición dada
        boolean ningunAdulto = personas.stream().noneMatch(persona -> persona.getEdad() >= 18);
        System.out.println("Boolean noneMatch mayor de edad: " + ningunAdulto);

        // OPERADORES TERMINALES COLECTORES
        // Agrupadores

        System.out.println("Agrupamiento de personas por ciudad");
        Map<String, List<Persona>> personasPorCiudades = personas.stream().collect(Collectors.groupingBy(Persona::getCiudad));

        personasPorCiudades.forEach((ciudad, pc) -> {
            System.out.println("Ciudad: " + ciudad);
            pc.forEach(System.out::println);
        });

        System.out.println("Recuento de personas por ciudad");
        Map<String, Long> recuentoPorCiudades = personas.stream().collect(Collectors.groupingBy(Persona::getCiudad, Collectors.counting()));
        recuentoPorCiudades.forEach((ciudad, count) -> {
            System.out.println(ciudad + " - " + count);
        });

        // Particionado - partir resultados de un stream en 2 en función de una condición
        System.out.println();
        System.out.println("Obtener particionados las personas mayores y menores de edad");
        Map<Boolean, List<Persona>> particionAdultos =
                personas.stream().collect(Collectors.partitioningBy(per -> per.getCiudad().equals("Bilbao")));
        System.out.println("Personas fuera de Bilbao:");
        particionAdultos.get(false).forEach(System.out::println);
        System.out.println("Personas de Bilbao:");
        particionAdultos.get(true).forEach(System.out::println);

        // Lazy mode
        System.out.println("LAZY MODE");
        List<String> nombres = new ArrayList<>();
        nombres.add("Ana");
        nombres.add("Eva");
        nombres.add("María");
        Stream<String> flujoN = nombres.stream().filter(n -> n.startsWith("A"));
        nombres.add("Amaia");
        nombres.add("Angel");
        flujoN.forEach(System.out::println);

        // No se puede reaprovechar un flujo
        

    }
}
