package es.ipartek.ejemplo;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

public class AppHashMap {

    public static void main(String[] args) {

        Map<String, Persona> listado = new HashMap<>();

        // Metodo PUT registramos clave y valor
        // PUT retorna NULL si la clave indicada no existe
        // PUT retorna el valor anterior si ya existe la clave indicada, insertando el dado
        listado.put("12345678K", new Persona("12345678K", "Pepe", 20));
        listado.put("49596079J", new Persona("49596079J", "Luis", 25));
        listado.put("43993820S", new Persona("43993820X", "Laura", 30));
        // Nos retorna el objeto Persona asignado a la clave existente antes de sustituirlo
        Persona resultado = listado.put("43993820S", new Persona("43993820S", "Silvia", 18));
        //System.out.println(resultado);

        // OBTENER VALOR del Mapa
        // METODO GET( clave ) -> Nos devuelve el valor asociado a la clave si existe, si no
        // retorna NULL
        Persona p = listado.get("12345678K");
        //System.out.println(p);

        // METODO getDefault( clave, valor_por_defecto )
        // Nos devuelve el valor asociado a la clave ( si existe ), y si no existe,
        // nos devuelve el valor indicado como por defecto.
        p = listado.getOrDefault("00000", new Persona("00000000K", "Sin nombre", 0) );
        //System.out.println(p);

        // METODO remove() eliminar el valor con la clave indicada
        // Nos retorna el valor eliminado existe o NULL si no existe
        //System.out.println("Valor eliminado: " + listado.remove("000000"));
        //System.out.println("DESPUES: " + listado.get("49596079J"));

        // METODO containsKey( clave ) -> Indica si una clave existe o no existe
        boolean registrado = listado.containsKey("12345678K");
        //System.out.println("La clave existe: " +registrado);

        // METODO containsValue( valor ) -> Indica si ese valor está registrado
        Persona buscada = new Persona("12345678K", "Pepe", 20);
        boolean existente = listado.containsValue(buscada);
        //System.out.println("El valor existe: "+ existente);

        // METODO replace( clave, valor ) -> Reemplazar el valor asociado a la clave indicada
        // si existe y retorna el valor anterior
        // PERO!!!! -> Si la clave no existe, retorna NULL y no inserta valor
        p = listado.replace("00000000", new Persona("12345678K", "Maria", 25));
        System.out.println(p);
        System.out.println("VALOR ACTUAL: " + listado.get("00000000"));

        // RECORRIDO DE MAPAS
        // Recorriendo las parejas de clave - valor
        System.out.println("Recorrido clave-valor 1");
        Set<Map.Entry<String, Persona>> entradas = listado.entrySet();
        for( Map.Entry<String, Persona> tupla : entradas ) {
            System.out.println(tupla.getKey() + " - " + tupla.getValue());
        }
        System.out.println("Recorrido clave-valor 2");
        listado.forEach( ( clave, valor ) -> {
            System.out.println(clave + " - " + valor);
        });
        // Recorrer unicamente los valores
        // forma 1
        System.out.println("Recorrido de valores 1");
        for( Persona persona : listado.values()) {
            System.out.println(persona);
        }
        // forma 2
        System.out.println("Recorrido de valores 2");
        listado.values().forEach(System.out::println);

        // Recorrido unicamente de las claves
        System.out.println("Reccorrido de claves 1");
        for( String clave: listado.keySet()) {
            System.out.println(clave);
        }
        System.out.println("Recorrido de claves 2");
        listado.keySet().forEach(System.out::println);

        // Metodos de longitud / ocupacion
        // Obtener la longitud de mapa
        int longitud = listado.size();
        // Comprobar si el mapa esta vacio
        boolean esVacio = listado.isEmpty();
        // Vaciado del mapa
        listado.clear();


    }
}
