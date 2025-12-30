package es.ipartek.ejercicioHerencia1;

public class App {
    public static void main(String[] args) {

        Cliente clte = new Cliente("1234567X", "Pepe", "pepe@pepe.com");


        Cuenta[] ctas = new Cuenta[] {
                new Cuenta("542763523", 100, 5),
                new CuentaBonificada("76234576416", 200, 6, 300),
                new CuentaOro("34875234", 1000, 5, 10),
                new CuentaOro("34875234", 2000, 5, 15),
                new CuentaOro("34875234", 5000, 5, 6),
                new CuentaOro("34875234", 1300, 5, 12)
        };

        clte.setCuentas(ctas);

        System.out.println(clte.obtenerCapital());
        System.out.println(clte.obtenerDetalles());

    }
}
