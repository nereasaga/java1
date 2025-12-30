package es.ipartek;

public class App {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        Perro objPerro = new Perro("Puppy", "Pastor");
        // Instanciamos persona con 1 perro
        Persona objPersona = new Persona("Jhonny", 20, objPerro );
        // Obtener datos de la persona
        System.out.println(objPersona.getNombre());
        System.out.println(objPersona.getEdad());
        // Obtener datos de la mascota
        System.out.println(objPersona.getMascota().getNombre());
        System.out.println(objPersona.getMascota().getRaza());

        // Obtener la referencia al objeto asociado ( mascota )
        Perro objPerro2 = objPersona.getMascota();  // Obtenemos referencia a objeto Perro
        objPerro2.setNombre("Tanis");               // Modificamos nombre de la mascota
        // El nombre de la mascota queda modificado
        System.out.println(objPersona.getMascota().getNombre());  // Tanis

        // Instanciado un nuevo objeto Perro y lo hemos asociado al objeto Persona
        Perro objPerroNuevo = new Perro("Lolo", "Caniche");
        objPersona.setMascota(objPerroNuevo);
        // Obtener nombre de la mascota ( este es un objeto completamente nuevo )
        System.out.println(objPersona.getMascota().getNombre());  // Lolo

        // --------------------------------------------------------------------
        // Instanciamos una persona SIN mascota
        Persona persona = new Persona("Roberto", 20);
        // Al no indicar mascota la referencia es NULL -> no referencia a ningun objeto
        if ( persona.getMascota() != null ) {   // Debemos comprobarlo
            // SI tiene mascota, podemos obtener su nombre
            System.out.println(persona.getMascota().getNombre());
        } else {
            System.out.println("No tiene mascota");
        }
        // Asignamos un nuevo objeto Perro como mascota
        persona.setMascota( new Perro("Rufo", "Ratonero"));
        System.out.println(persona.getMascota().getNombre());

        // --------------------------------------------------------------------
        // Instanciamos array de objetos Gato
        Gato[] gatos = new Gato[] {
                new Gato("mizifu"),
                new Gato("cascabel")
        };
        // Instanciamos persona con N gatos.
        Persona persona2 = new Persona("Paulo", 20, gatos);

        // Comprobar si tiene gatos
        if ( persona2.getGatos() != null ) {
            // La persona tiene gatos
            System.out.println("Numero de gatos: " + persona2.getGatos().length);
            if ( persona2.getGatos().length >= 2 ) {
                // Obtener el nombre del segundo GATO de esta persona
                System.out.println(persona2.getGatos()[1].getNombre());
                // Cambiar el nombre del segundo gato de la persona
                persona2.getGatos()[1].setNombre("Kolo");
            }
        } else {
            System.out.println("La persona no tiene gatos.");
        }
    }
}