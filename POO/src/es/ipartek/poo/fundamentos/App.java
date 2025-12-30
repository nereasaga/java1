package es.ipartek.poo.fundamentos;

public class App {
    public static void main(String[] args) {

        // Declaración
        Automovil obj;      // null
        // Instanciación
        // Instanciado el obj con el constructor predeterminado, que desaparece al declarar el constructor
        // parametrizado
        //      obj = new Automovil();
        // Instanciado el obj automóvil con el constructor parametrizado + inicializado
        obj = new Automovil("123432", "Seat", "Rojo", 3, 1.2);
        Automovil obj3 = obj;           // Dos variables referenciando al mismo vehículo
        // Inicialización manual del objeto
        // Modifico matricula
        obj.setMatricula("123112");
        System.out.println(obj.getMatricula());
//        obj.modelo = "Seat";
//        obj.color = "Rojo";
//        obj.cilindrada = 1.2;
//        obj.puertas = 3;
        // Llamada a métodos
        obj.arrancar();
        System.out.println("El coche está arrancado: " + obj.arrancado);
        obj.parar();
        System.out.println("El coche está arrancado: " + obj.arrancado);


        // Declaración e instanciación
        Automovil obj2 = new Automovil();
        obj2.setMatricula("342342");
        System.out.println(obj2.getMatricula());
        // obj2.modelo = "Fiat";
        // obj2.cilindrada = 1.4;
        // obj2.puertas = 5;
        // Llamar a sus métodos
        obj2.arrancar();
        System.out.println("El coche 1 está arrancado: " + obj.arrancado);
        System.out.println("El coche 2 está arrancado: " + obj2.arrancado);

    }
}
