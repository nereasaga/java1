package es.ipartek.ejercicioMapas2;

import es.ipartek.ejercicioMapas2.exceptions.AlumnoNoRegistradoException;
import es.ipartek.ejercicioMapas2.exceptions.AlumnoYaRegistradoException;
import es.ipartek.ejercicioMapas2.exceptions.AsignaturaNoRegistradaException;

import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;

public class Calificaciones {
    TreeMap<String, TreeMap<Asignaturas, Float>> notas;

    public Calificaciones() {
        this.notas = new TreeMap<>();
    }

    public Calificaciones(TreeMap<String, TreeMap<Asignaturas, Float>> notas) {
        this.notas = notas;
    }

    public void mostrarTodo() {
        this.notas.forEach((alumno, calificaciones) -> {
            System.out.println(alumno);
            calificaciones.forEach((asignatura, nota) -> {
                System.out.printf("\t%s\t\t%.2f\n", asignatura, nota);
            });
        });
    }

    public void registrarAlumno(String alumno) throws AlumnoYaRegistradoException {
        if (!notas.containsKey(alumno)) {
            this.notas.put(alumno, new TreeMap<>());
        } else {
            throw new AlumnoYaRegistradoException();
        }
    }

    public void registrarAsignatura(String alumno, Asignaturas asignatura, Float calificacion) throws AlumnoNoRegistradoException {
        if (notas.containsKey(alumno)) {
            Map<Asignaturas, Float> asignaturas = notas.get(alumno);
            asignaturas.put(asignatura, calificacion);
        } else {
            throw new AlumnoNoRegistradoException();
        }
    }

    public void mostrarCalificacionesAlumno(String alumno) throws AlumnoNoRegistradoException {
        if (notas.containsKey(alumno)) {
            Map<Asignaturas, Float> asignaturas = notas.get(alumno);
            asignaturas.forEach((asignatura, aFloat) -> System.out.printf("%s : %.2f\n", asignatura, aFloat));
        } else {
            throw new AlumnoNoRegistradoException();
        }
    }

    public void mostrarCalificacionesAsignatura(Asignaturas asignatura) {
        notas.forEach(new BiConsumer<String, TreeMap<Asignaturas, Float>>() {
            @Override
            public void accept(String s, TreeMap<Asignaturas, Float> asignaturasFloatTreeMap) {
                asignaturasFloatTreeMap.forEach(new BiConsumer<Asignaturas, Float>() {
                    @Override
                    public void accept(Asignaturas asignaturas, Float aFloat) {
                        if (asignaturas.equals(asignatura)) System.out.printf("%s : %.2f\n", asignatura, aFloat);
                    }
                });
            }
        });
    }

    public float ObtenerCalificacionAlumno(String alumno, Asignaturas asignatura)
            throws AlumnoNoRegistradoException, AsignaturaNoRegistradaException {
        if (!this.notas.containsKey(alumno))
            throw new AlumnoNoRegistradoException();
        if (!this.notas.get(alumno).containsKey(asignatura))
            throw new AsignaturaNoRegistradaException();
        return this.notas.get(alumno).get(asignatura);

        /*if (notas.containsKey(alumno)) {
            Map<Asignaturas, Float> asignaturas = notas.get(alumno);
            if (asignaturas.containsKey(asignatura)) {
                return asignaturas.get(asignatura);
            } else {
                throw new AsignaturaNoRegistradaException();
            }
        } else {
            throw new AlumnoNoRegistradoException();
        }*/
    }

    public float ObtenerPromedioCalificacionesAsignatura(Asignaturas asignatura) {
        float sumatorio = 0.0f;
        int recuento = 0;

        for (TreeMap<Asignaturas, Float> calificaciones : this.notas.values()) {
            Float nota = calificaciones.get(asignatura);
            if (nota != null) {
                sumatorio += nota;
                recuento++;
            }
        }
        return sumatorio / recuento;
    }

    public float ObtenerPromedioCalificacionesAlumno(String alumno ) throws AlumnoNoRegistradoException {
            if (!notas.containsKey(alumno)) throw new AlumnoNoRegistradoException();
            float sum = 0.0f;
            int count = 0;

            for (Float nota : this.notas.get(alumno).values()) {
                if (nota != null) {
                    sum += nota;
                    count++;
                }
            }
        return sum/count;
    }


}
