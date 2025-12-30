package es.ipartek.ejercicioMapas2;

import es.ipartek.ejercicioMapas2.exceptions.AlumnoNoRegistradoException;
import es.ipartek.ejercicioMapas2.exceptions.AsignaturaNoRegistradaException;

import java.util.TreeMap;

public class App {
    public static void main(String[] args) {
        TreeMap<String, TreeMap<Asignaturas, Float>> notas = new TreeMap<>();

        // Datos para Alejandro Gómez
        TreeMap<Asignaturas, Float> notasAlejandro = new TreeMap<>();
        notasAlejandro.put(Asignaturas.Matematicas, 8.5f);
        notasAlejandro.put(Asignaturas.Historia, 7.0f);
        notasAlejandro.put(Asignaturas.Lengua, 4.0f);
        notasAlejandro.put(Asignaturas.Geografia, 7.5f);
        notas.put("Alejandro Gómez", notasAlejandro);

// Datos para Sofía Martínez
        TreeMap<Asignaturas, Float> notasSofia = new TreeMap<>();
        notasSofia.put(Asignaturas.Historia, 8.8f);
        notasSofia.put(Asignaturas.Lengua, 9.5f);
        notasSofia.put(Asignaturas.Geografia, 9.0f);
        notas.put("Sofía Martínez", notasSofia);

// Datos para David Pérez
        TreeMap<Asignaturas, Float> notasDavid = new TreeMap<>();
        notasDavid.put(Asignaturas.Matematicas, 4.2f);
        notasDavid.put(Asignaturas.Historia, 6.8f);
        notasDavid.put(Asignaturas.Lengua, 5.5f);
        notasDavid.put(Asignaturas.Geografia, 7.0f);
        notas.put("David Perez", notasDavid);

// Instancia de objeto Calificaciones con datos
        Calificaciones calificaciones = new Calificaciones(notas);

        try {
            System.out.println("Calificaciones David Perez");
            calificaciones.mostrarCalificacionesAlumno("David Perez");
            System.out.println("Calificaciones Matematicas");
            calificaciones.mostrarCalificacionesAsignatura(Asignaturas.Matematicas);
            System.out.println("Calificaciones Historia Sofia Martinez");
            System.out.println(calificaciones.ObtenerCalificacionAlumno("Sofía Martínez", Asignaturas.Historia));
            System.out.println("Promedio Alejandro");
            System.out.println(calificaciones.ObtenerPromedioCalificacionesAlumno("Alejandro Gómez"));
            System.out.println("Promedio geografía");
            System.out.println(calificaciones.ObtenerPromedioCalificacionesAsignatura(Asignaturas.Geografia));
        } catch (AlumnoNoRegistradoException e) {
            System.out.println(e.getMessage());
        } catch (AsignaturaNoRegistradaException e) {
            System.out.println(e.getMessage());
        }




    }
}
