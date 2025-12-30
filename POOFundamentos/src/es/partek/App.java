package es.partek;

public class App {

    public static void main(String[] args) {

        // DECLARACION
        Automovil obj;

        // INSTANCIACION
        // Instanciado el objeto con el constructor predeterminado ( que desaparece al declarar
        // el constructor parametrizado )
        obj = new Automovil();
        // Inicializacion propiedad a propiedad
        obj.setMatricula("1029354");
        obj.setModelo("SEAT");
        obj.setColor("ROJO");
        obj.setCilindrada(1.2);
        obj.setPuertas(3);

        // Instanciado el objeto automovil con el constructor parametrizado + inicializado
        obj = new Automovil("1029354", "SEAT", "ROJO", -3, 1.2);
        // Modifico matricula
        obj.setMatricula("1102XJD");
        System.out.println("Nueva matricula: " + obj.getMatricula());
        // Modifico el numero de puertas
        obj.setPuertas(20);
        System.out.println("Numero de puertas: " + obj.getPuertas());

        // Llamada a sus métodos
        obj.arrancar();
        System.out.println("El coche esta arrancado: " + obj.arrancado);
        obj.parar();
        System.out.println("El coche esta arrancado: " + obj.arrancado);

    }

}
