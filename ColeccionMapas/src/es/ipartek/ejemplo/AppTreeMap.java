package es.ipartek.ejemplo;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class AppTreeMap {

    public static void main(String[] args) {

        Map<String, Persona> listado = new TreeMap<>();
        // Metodo PUT registramos clave y valor
        listado.put("JJJJ", new Persona("12345678K", "Pepe", 20));
        listado.put("XXXX", new Persona("49596079J", "Luis", 25));
        listado.put("AAAA", new Persona("43993820X", "Laura", 30));
        // Recorrido
        listado.forEach((clave, valor) -> {
            System.out.println(clave + " -> " + valor);
        });
    }

}
