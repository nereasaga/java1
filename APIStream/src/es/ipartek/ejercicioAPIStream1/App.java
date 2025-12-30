package es.ipartek.ejercicioAPIStream1;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class App {

    public static List<Vuelo> mismoOrigen(List<Vuelo> vuelos, String origen) {
        return vuelos.stream().filter(v -> v.getOrigen().equalsIgnoreCase(origen)).toList();
    }

    public static List<String> codigoOrigen(List<Vuelo> vuelos, String origen) {
        return vuelos.stream().filter(v -> v.getOrigen().equalsIgnoreCase(origen)).map(Vuelo::getCodigoVuelo).toList();
    }
    //Método que devuelve el vuelo con más pasajeros
    public static Vuelo maxPasajeros(List<Vuelo> vuelos) {
        return vuelos.stream().max(Comparator.comparingInt(Vuelo::getNumeroPasajeros)).orElse(null);
    }
    // Método que obtiene una lista con todos los vuelos ordenados por número de pasajeros en orden descendente.
    public static List<Vuelo> ordenDesc(List<Vuelo> vuelos) {
        return vuelos.stream().sorted(Comparator.comparingInt(Vuelo::getNumeroPasajeros).reversed())
                .collect(Collectors.toList());
    }
    // 5.- Método que retorna el total de pasajeros viajando entre todos los vuelos registrados
    public static int sumPasajeros(List<Vuelo> vuelos) {
        return vuelos.stream().mapToInt(v -> v.getNumeroPasajeros()).sum();
    }
    // Método que retorna todos los vuelos de una determinada fecha indicada ordenados por hora de llegada
    public static List<Vuelo> ordenLLegada(List<Vuelo> vuelos, LocalDate fecha) {
        return vuelos.stream().filter(v -> v.getFechaSalida().equals(fecha)).sorted(Comparator.comparing(Vuelo::getHoraLlegada))
                .toList();
    }
    // Método que retorne el código del vuelo con más pasajeros registrado
    public static String codigoMasPasajeros(List<Vuelo> vuelos) {
        return vuelos.stream().max(Comparator.comparingInt(Vuelo::getNumeroPasajeros)).map(Vuelo::getCodigoVuelo).orElse("No hay vuelos");
    }

    // Método que retorna un mapa map<Boolean, List<Vuelo>> conteniendo los vuelos con un número de pasajeros por encima
    //  y por debajo del indicado. ( emplea Collectors.Partitioning ) )
    public static Map<Boolean, List<Vuelo>> vuelosPasajeros(List<Vuelo> vuelos, int numPasajeros) {
        return vuelos.stream().collect(Collectors.partitioningBy(v -> v.getNumeroPasajeros() > numPasajeros));
    }

    //  Método que retorna un mapa map<String, List<Vuelo>> conteniendo todos los vuelos agrupados por ciudad de destino
    public static Map<String, List<Vuelo>> vuelosPorCiudad(List<Vuelo> vuelos) {
        return vuelos.stream().collect(Collectors.groupingBy(v -> v.getDestino()));
    }

    // Método que retorna un valor lógico indicando si hay algún vuelo con más de una determinada cantidad de pasajeros
    public static boolean excedeNPasajeros(List<Vuelo> vuelos, int pasajeros) {
        return vuelos.stream().anyMatch(v -> v.getNumeroPasajeros() > pasajeros);
    }

    // Método que retorna el primer vuelo que llega a una determinada ciudad de destino
    public static Vuelo primerVuelo(List<Vuelo> vuelos, String destino) {
        // return vuelos.stream().filter(v -> v.getDestino().equalsIgnoreCase(destino))
        //        .sorted(Comparator.comparing(Vuelo::getHoraLlegada)).findFirst().orElse(null);
        return vuelos.stream().filter(v-> v.getDestino().equalsIgnoreCase(destino))
                .min(Comparator.comparing(Vuelo::getHoraLlegada)).orElse(null);
    }

    // Método que retorna la media de pasajeros que viajan a una determinada ciudad de destino.
    public static double mediaPasajeros(List<Vuelo> vuelos, String destino) {
       return vuelos.stream().filter(v -> v.getDestino().equalsIgnoreCase(destino))
               .mapToInt(Vuelo::getNumeroPasajeros).average().orElse(0);
    }

    // Método que retorna un mapa map<String, Long> que retorna el total de vuelos por cada ciudad de destino.
    public static Map<String, Long> totalVuelos(List<Vuelo> vuelos, String destino) {
        return vuelos.stream().collect(Collectors.groupingBy(Vuelo::getDestino, Collectors.counting()));
    }

    // Método que retorna un mapa map<String, Long> que retorna el total de pasajeros que viajan en los vuelos a cada ciudad de destino
    public static Map<String, Long> totalPasajerosPorDestino(List<Vuelo> vuelos) {
        return vuelos.stream().collect(Collectors.groupingBy(Vuelo::getDestino, Collectors.summingLong(Vuelo::getNumeroPasajeros)));
    }


    public static void main(String[] args) {

        List<Vuelo> vuelos = List.of(
                new Vuelo("IB100", "Madrid", "París", LocalDate.of(2025,10,7), LocalTime.of(9,45), 180),
                new Vuelo("IB200", "Madrid", "Londres", LocalDate.of(2025,10,7), LocalTime.of(11,30), 200),
                new Vuelo("IB300", "Barcelona", "Roma", LocalDate.of(2025,10,8), LocalTime.of(14,15), 150),
                new Vuelo("IB400", "Madrid", "Nueva York", LocalDate.of(2025,10,9), LocalTime.of(17,0), 350),
                new Vuelo("IB500", "Lisboa", "Madrid", LocalDate.of(2025,10,7), LocalTime.of(13,10), 120),
                new Vuelo("IB600", "París", "Madrid", LocalDate.of(2025,10,8), LocalTime.of(10,0), 140),
                new Vuelo("IB700", "Madrid", "Roma", LocalDate.of(2025,10,8), LocalTime.of(15,45), 160),
                new Vuelo("IB800", "Barcelona", "Londres", LocalDate.of(2025,10,9), LocalTime.of(12,0), 175)
        );

        List<Vuelo> origenMadrid = mismoOrigen(vuelos, "Madrid");
        origenMadrid.forEach(System.out::println);
        List<String> codOrigenParis = codigoOrigen(vuelos, "París");
        codOrigenParis.forEach(System.out::println);
        System.out.println(maxPasajeros(vuelos).toString());
        System.out.println("Orden desc:");
        System.out.println(ordenDesc(vuelos));
        System.out.println("Suma pasajeros");
        System.out.println(sumPasajeros(vuelos));
        System.out.println("Orden llegada");
        System.out.println(ordenLLegada(vuelos, LocalDate.of(2025, 10, 8) ));
        System.out.println("Código del vuelo con más pasajeros");
        System.out.println(codigoMasPasajeros(vuelos));
        System.out.println("Map con num pasajeros por encima y por debajo");
        System.out.println(vuelosPasajeros(vuelos, 200));
        System.out.println("Agrupado por Ciudad");
        System.out.println(vuelosPorCiudad(vuelos));
        System.out.println("Excede num pasajeros");
        System.out.println(excedeNPasajeros(vuelos, 100));
        System.out.println("Media pasajeros");
        System.out.println(mediaPasajeros(vuelos, "Madrid"));


    }
}
