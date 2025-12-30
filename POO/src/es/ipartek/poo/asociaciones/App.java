package es.ipartek.poo.asociaciones;

public class App {
    public static void main(String[] args) {
        Perro objPerro = new Perro("Puppy", "pastor");
        Persona objPersona = new Persona("Johnny", 20, objPerro);

        // Persona objPersona = new Persona("Johnny", 20, new Perro("Puppy", "pastor"));
        // Obtener nombre persona
        System.out.println(objPersona.getNombre());
        // Obtener edad persona
        System.out.println(objPersona.getEdad());
        // Encadenamiento
        // Obtener nombre de su mascota
        System.out.println(objPersona.getMascota().getNombre());
        // Obtener raza de mascota de persona
        System.out.println(objPersona.getMascota().getRaza());

        // Obtener la referencia al objeto asociado (mascota)
        Perro objMascota = objPersona.getMascota();
        objMascota.setNombre("Pipo");
        // Obtener nombre de su mascota
        System.out.println(objPersona.getMascota().getNombre());

        // Instancia de un nuevo objeto Perro y asociar a objeto Persona
        Perro objPerroNuevo = new Perro("Lolo", "caniche");
        objPersona.setMascota(objPerroNuevo);
        // Obtener nombre de su mascota
        System.out.println(objPersona.getMascota().getNombre());

        System.out.println("----------");

        // Instanciar persona sin mascota
        Persona objPersona2 = new Persona("Pepe", 30);
        objPersona2.setMascota(new Perro("Rufo", "ratonero"));
        if (objPersona2.getMascota() != null) {
            // Si tiene mascota
            System.out.println(objPersona2.getMascota().getNombre());
        } else {
            System.out.println("No tiene mascota");
        }

        // Añadir gatos
        Gato[] gatos = new Gato[] {
                new Gato("Misifú"),
                new Gato("Cascabel")
        };
        Persona objPersona3 = new Persona("Pepa", 20, gatos);
        // Comprobar si tiene gatos
        if (objPersona3 != null) {
            System.out.println("Num de gatos: " + objPersona3.getGatos().length);
            if (objPersona3.getGatos().length >=2) {
                // Obtener nombre de 2º gato
                System.out.println(objPersona3.getGatos()[1].getNombre());
                // Cambiar nombre del segundo gato de la persona
                objPersona3.getGatos()[1].setNombre("Pipi");
            }
        } else {
            System.out.println("La persona no tiene gatos");
        }




    }
}
