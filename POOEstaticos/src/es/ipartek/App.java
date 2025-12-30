package es.ipartek;

public class App {
    public static void main(String[] args) {
       /*
        // Acceso a miembros estáticos a través de la clase
        System.out.println(Contador.getTotalContador());
        Contador.setTotalContador(10);
        System.out.println(Contador.getTotalContador());

        // Acceso a los miembros no estaticos a traves del objeto
        Contador obj = new Contador();
        obj.setIdentificador("Ana");
        System.out.println(obj.getIdentificador());
        // Acceso a miembros estáticos a través del objeto
        int x = obj.getTotalContador();     // Posible, pero no correcto

        Contador obj1 = new Contador();
        Contador obj2 = new Contador();
        Contador obj3 = new Contador();
        // Acceso a miembros estáticos desde los objetos - No recomendado
        Contador.setTotalContador(100);
        System.out.println(obj1.getTotalContador());
        System.out.println(obj2.getTotalContador());
        System.out.println(obj3.getTotalContador());
        */
        /*
        Cuenta obj1 = new Cuenta("Pepe", 1200);
        System.out.println(Cuenta.getCuentasCreadas());
        Cuenta obj2 = new Cuenta("Luis", 1300);
        System.out.println(Cuenta.getCuentasCreadas());
        Cuenta obj3 = new Cuenta("Pipi", 300);
        // Muestra num de objetos creados
        System.out.println(Cuenta.getCuentasCreadas());
        System.out.println("Saldo total: " + Cuenta.getSaldoTotal());
        // Cierro una - resto una
        obj1.cerrarCuenta();
        System.out.println(Cuenta.getCuentasCreadas());
        System.out.println("Saldo total: " + Cuenta.getSaldoTotal());
        */
        /*
        Conexion obj1 = Conexion.obtenerConexion("ID00");
        Conexion obj2 = Conexion.obtenerConexion("ID01");
        Conexion obj3 = Conexion.obtenerConexion("ID02");
        System.out.println(obj1.getIdentificador());
        System.out.println(obj2.getIdentificador());
        System.out.println(obj3.getIdentificador());
        */

        Valor v1 = new Valor(10);
        Valor v2 = new Valor(5);
        // v1.sumar(v2);        // Modifica el obj v1 contra el que se invoca
        // Método estático que genera o realiza una operación entre objetos de la clase sin manipular
        Valor v3 = Valor.sumar(v1, v2);
        System.out.println(v1.getNum());
        System.out.println(v2.getNum());
        System.out.println(v3.getNum());
        System.out.println("Es v1 mayor que v2: " + Valor.mayor(v1, v2));
        System.out.println("Es v1 menor que v2: " + Valor.menor(v1, v2));
    }

}
