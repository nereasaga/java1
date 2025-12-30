package es.ipartek;

public class App {
    public static void main(String[] args) {
        Perro objPerro = new Perro("Kinder", "Boxer");
        System.out.println("Nombre: " + objPerro.getNombre());
        System.out.println("Raza: " + objPerro.getRaza());

        objPerro.mostrarDetalle();

        Gato objGato = new Gato("Misi", true);
        objGato.mostrarDetalle();

        GatoDomestico objGatoD = new GatoDomestico("Fuci", true);
        objGatoD.mostrarDetalle();

        // Polimorfismo
        Animal objAnimal = new Perro("Txatxi", "Boxer");
        objAnimal.mostrarDetalle();
        // Txatxi queda desreferenciado -> será eliminado por el recolector
        objAnimal = new Gato("Sia", true);
        objAnimal.mostrarDetalle();

        // Método mostrarDetalle es polimórfico = tiene diferentes formas

        // Encapsulado (casting, instanciar clase superior)
        Animal[] zoologico = new Animal[] {
                new Gato("Misi", true),
                new Perro("Kinder", "Boxer")
                };

        for (Animal animal : zoologico) {
            animal.mostrarDetalle();
        }

        // No van a salir métodos de GatoDomestico por haber encapsulado en un tipo superior
        Animal animal = new GatoDomestico("Pipi", true);

        // Downcasting
        // Comprobar tipo
        if (animal instanceof GatoDomestico) {
            // casting -> asignar el objeto a una variable de instancia de su propio tipo
            GatoDomestico gato = (GatoDomestico)animal;
            // Acceder a propiedades y métodos específicos propios del objeto
            System.out.println(gato.isVacunado());
        }

    }
}
