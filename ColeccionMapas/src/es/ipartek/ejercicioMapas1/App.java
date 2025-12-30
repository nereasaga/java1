package es.ipartek.ejercicioMapas1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.BiConsumer;

public class App {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        String frase;
        String[] fragmentos;

        System.out.println("Introduce una frase");
        frase = scr.nextLine();
        fragmentos = frase.split("\\s+");

        Map<String, Integer> frecuencias = new HashMap<>();

        for (String p : fragmentos) {
/*            if (frecuencias.containsKey(p)) {
                frecuencias.put(p, frecuencias.get(p) + 1);
            } else {
                frecuencias.put(p, 1);
            }*/
            frecuencias.put(p, frecuencias.getOrDefault(p, 0 )+1);

        }

        frecuencias.forEach(new BiConsumer<String, Integer>() {
            @Override
            public void accept(String s, Integer integer) {
                System.out.printf("%s - %d\n", s, integer);
            }
        });

        frecuencias.forEach((p, recuento) -> {
            System.out.printf("%s - %d\n", p, recuento);
        });






    }
}
