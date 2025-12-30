package es.ipartek;

public class Operaciones {

    public static Valor sumar(Valor v1, Valor v2) {
        return new Valor(v1.num + v2.num);
    }

    public static boolean  mayor(Valor v1, Valor v2) {
        return v1.num > v2.num;
    }

    public static boolean  menor(Valor v1, Valor v2) {
        return v1.num < v2.num;
    }

}
