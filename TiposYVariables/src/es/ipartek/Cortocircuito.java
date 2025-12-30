package es.ipartek;

public class Cortocircuito {

    public static boolean check() {
        System.out.println("Validando...");
        return true;
    }

    public static void main(String[] args) {

        boolean ok;
        boolean activo = true;

        // Evaluación en cortocircuito de &&
        // True
        ok = activo && check();
        System.out.println(ok);

        // False y sin validando
        activo = false;
        ok = activo && check();
        System.out.println(ok);

        // False y con validando
        ok = activo & check();
        System.out.println(ok);

        // True y validando
        ok = activo | check();
        System.out.println(ok);
    }
}
