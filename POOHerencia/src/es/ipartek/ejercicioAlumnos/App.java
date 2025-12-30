package es.ipartek.ejercicioAlumnos;

import es.ipartek.ejercicioAlumnos.modelo.*;

public class App {

    public static void main(String[] args) {

        Persona luis = new Persona("Luis", "Perez", 20, "none@none.com");
        Alumno andres = new Alumno("Andres", "Ramirez", 20, "none@none.com",
                "ColegioMayor", 6.0f, 2.0f, 6.5f);
        AlumnoInternacional peter = new AlumnoInternacional("Peter", "Wilson", 20, "none@none.com",
                "ColegioMayor", 6.0f, 2.0f, 6.5f, "Gran Bretaña", 6.7f);
        AlumnoInternacional yuri = new AlumnoInternacional("Yuri", "Mirov", 20, "none@none.com",
                "ColegioMayor", 6.0f, 2.0f, 6.5f, "Polonia", 6.7f);
        AlumnoTransferido rodolfo = new AlumnoTransferido("Rodolfo", "Mendez", 20, "none@none.com",
                "ColegioMayor", 6.0f, 2.0f, 6.5f, "Colegio del Valle");
        Profesor lucia = new Profesor("Lucia", "Perez", 20, "luisa@none.com", "Matematicas");
        Profesor mario = new Profesor("Mario", "Perez", 20, "mario@none.com", "Historia");

        Persona[] personas = new Persona[] {
                luis, andres, peter, yuri, rodolfo, lucia, mario
        };
        for( Persona persona: personas) {
            System.out.println("Datos persona: " + persona.getNombre() + " " + persona.getApellidos());
            if ( persona instanceof Alumno alumno ) {
                System.out.println("Calificaciones");
                System.out.println("Castellano: " + alumno.getCalificacionCastellano());
                System.out.println("Historia: " + alumno.getCalificacionHistoria());
                System.out.println("Castellano: " + alumno.getCalificacionCastellano());
            }
        }

        Alumno[] alumnos = new Alumno[] {
                andres, yuri, peter, rodolfo
        };

        float sumaIdiomas = 0.0f;
        int totalIdiomas = 0;
        for( Alumno alumno: alumnos) {
            System.out.println(alumno);
            System.out.println("Calificacion promedio: " + alumno.calcularPromedio());
            if ( alumno instanceof AlumnoInternacional alumnoInt) {
                sumaIdiomas += alumnoInt.getCalificacionIdioma();
                totalIdiomas++;
            }
        }
        System.out.println("Media de calificacion idiomas: " + sumaIdiomas/totalIdiomas);

        // No puede asignar objetos Profesor ni Persona como tutorizados
        // lucia.tutoriza(luis);
        //lucia.tutoriza(mario);

        // Si puede tutorizar a cualquiera tipo de alumno o subtipo
        //lucia.tutoriza(andres);
        //lucia.tutoriza(rodolfo);
        //lucia.tutoriza(yuri);
        lucia.tutoriza(peter);

        System.out.println(lucia);
    }

}
