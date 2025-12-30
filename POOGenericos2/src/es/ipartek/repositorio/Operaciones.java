package es.ipartek.repositorio;

import es.ipartek.modelo.IMedible;

public class Operaciones {

    public static <T> void visualizar(T obj) {
        if (obj != null) System.out.println(obj.toString());
    }

    public static <T> T primero(T[] objetos) {
/*        if (objetos.length == 0) return null;
        return objetos[0];*/
        if (objetos.length > 0) {
            return objetos[0];
        } else {
            return null;
        }
    }

    public static <T extends IMedible> double suma(T objA, T objB) {
        return objA.getMedida() + objB.getMedida();
    }

}
