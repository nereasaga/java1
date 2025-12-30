package es.ipartek.ejercicioCuentas;

public class App {
    public static void main(String[] args) {

        Cuenta[] cuentasCliente = new Cuenta[] {
                new Cuenta("10293456", 1200.0f, 2),
                new CuentaBonificada("43543433", 600.0f, 3, 200),
                new CuentaOro("5435454", 100.0f, 2, 10),
                new CuentaOro("445435435", 200.0f, 2, 15),
                new CuentaOro("5439384", 150.0f, 2, 15),
                new CuentaBonificada("436565433", 100.0f, 3, 200)
        };

        cuentasCliente[1].comprar(50);
        cuentasCliente[2].comprar(50);

        Cliente cliente = new Cliente("12345678X", "Pepe", "pepe@none.com", cuentasCliente);

        System.out.println(cliente.obtenerDetalles());

        System.out.println( "Total descuentos: " + cliente.obtenerDescuentos() );

        System.out.println("Detalles bonificadas");
        System.out.println( cliente.obtenerDetallesBonificadas() );
    }
}
