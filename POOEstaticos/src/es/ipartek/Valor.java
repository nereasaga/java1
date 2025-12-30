package es.ipartek;

public class Valor {

    int num;

    public Valor(int num) {
        this.num = num;
    }

    public int getNum() {
        return num;
    }

    public void sumar(Valor v) {
        this.num += v.num;
    }

    public void resta(Valor v) {
        this.num -= v.num;
    }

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
