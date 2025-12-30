package es.ipartek.EjercicioGenericos1.repo;

import es.ipartek.EjercicioGenericos1.modelo.IMedible;

public class Medidor {

    public static <T extends IMedible> T mayor(T[] valores ){
        T max = null;
        for (T obj: valores) {
            if (max == null) {
                max = obj;
            } else {
                max = (obj.getValor() > max.getValor() ? obj : max);
            }
        }
        return max;
    }

    public static <T extends IMedible> T menor(T[] valores ) {
        T min = null;
        for (T obj: valores) {
            if (min == null) {
                min = obj;
            } else {
                min = (obj.getValor() < min.getValor() ? obj : min);
            }
        }
        return min;
    }

    public static <T extends IMedible> double media(T[] valores ) {
        double suma = 0;
        for (T obj: valores) {
            suma += obj.getValor();
        }
        return suma/valores.length;

    }
}
