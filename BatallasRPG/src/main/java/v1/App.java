package v1;

import dao.ClaseDAO;
import dao.CrudDAO;
import dao.PersonajeDAO;
import datasource.Database;
import modelo.Batalla;
import modelo.Clase;
import modelo.Personaje;
import servicio.Servicio;
import servicio.ServicioImpl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void crearPersonaje() throws SQLException {
        Servicio servicio = new ServicioImpl();
        try {
            servicio.listarClases().forEach(System.out::println);
            long idIndicado = ConsoleHelper.pedirLong("Indica la clase del personaje:");
            if (servicio.listarClases().stream().anyMatch(c -> c.getId() == idIndicado)) {
                System.out.println("Has elegido " + idIndicado);
                String nombre = ConsoleHelper.pedirCadena("Introduce un nombre:");
                Clase clase = servicio.listarClases().stream()
                        .filter(c -> c.getId() == idIndicado)
                        .findFirst()
                        .orElse(null);
                Personaje nuevo = new Personaje(nombre, clase);
                servicio.crearPersonaje(nuevo);
                System.out.println("Personaje creado.");
            } else {
                System.out.println("Indica una clase válida.");
            }
        } catch (SQLException e) {
            System.out.println("Error al crear el personaje. " + e.getMessage());;
        }
    }

    public static void listarPersonajesApp() throws SQLException {
        Servicio servicio = new ServicioImpl();
        try {
            servicio.listarPersonajes().forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("Error al obtener los personajes. " + e.getMessage());
        }
    }

    public static void combatir() throws SQLException {
        Servicio servicio = new ServicioImpl();
        Personaje atacante = null;
        Personaje defensor = null;
        try {servicio.listarPersonajes().forEach(System.out::println);
            do {
                long idAtacante = ConsoleHelper.pedirLong("Selecciona un personaje atacante:");
                atacante = servicio.obtenerPersonaje(idAtacante);
                if (!(atacante == null)) System.out.println("Has elegido a " + atacante.getNombre());
            } while (atacante == null );

            do {
                long idDefensor = ConsoleHelper.pedirLong("Selecciona el personaje atacado:");
                defensor = servicio.obtenerPersonaje(idDefensor);
                if (defensor.getId() == atacante.getId()) {
                    System.out.println("El personaje atacante y el defensor no pueden ser el mismo.");
                } else {
                    System.out.println("Has elegido a " + defensor.getNombre());
                }
            } while ( defensor.getId() == atacante.getId());

            float puntosAtacante = atacante.calcularAtaque();
            float puntosDefensor = defensor.calcularAtaque();

            System.out.printf("COMBATE %s vs %s\n", atacante.getNombre(), defensor.getNombre());
            System.out.printf("ATACANTE: %f puntos\n", puntosAtacante);
            System.out.printf("ATACADO: %f puntos\n", puntosDefensor);

            Batalla batalla = null;

            if (puntosAtacante > puntosDefensor) {
                atacante.subirExperiencia(atacante.getNivel() * 10);
                defensor.setVida(defensor.getVida() - (int) (puntosAtacante - puntosDefensor));
                if (!defensor.estaMuerto()) defensor.setExperiencia(defensor.getExperiencia() * 3);
                batalla = servicio.combatePersonaje(atacante, defensor, atacante);
            } else if (puntosDefensor > puntosAtacante) {
                defensor.subirExperiencia(defensor.getNivel() * 10);
                atacante.setVida(atacante.getVida() - (int) (puntosDefensor - puntosAtacante));
                if (!atacante.estaMuerto()) atacante.setExperiencia(atacante.getExperiencia() * 3);
                batalla = servicio.combatePersonaje(atacante, defensor, defensor);
            }

            System.out.println("Resumen batalla:");
            System.out.println(batalla);
            System.out.println("Estado final de los personajes:");
            System.out.println(atacante);
            System.out.println(defensor);


        } catch (SQLException e) {
            System.out.println("Error al crear la batalla. " + e.getMessage());
        }
    }

    public static void listarBatallasApp() throws SQLException {
        Servicio servicio = new ServicioImpl();
        try {
            servicio.listarBatallas().forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("Error al obtener las batallas. " + e.getMessage());
        }
    }

    public static void crearClase() {
        Servicio servicio = new ServicioImpl();
        Clase clase = null;
        String nombre = ConsoleHelper.pedirCadena("Introduce el nombre de la nueva clase: ");
        float bonifVida = ConsoleHelper.pedirFloat
                ("Bonificación de ataque por vida ( 3.0 - 0.1 ):", 0.1f, 3.0f);
        float bonifExp = ConsoleHelper.pedirFloat
                ("Bonificación de ataque por experiencia ( 3.0 - 0.1 ):", 0.1f, 3.0f);
        float bonifNivel = ConsoleHelper.pedirFloat
                ("Bonificación de ataque por nivel ( 3.0 - 0.1 ): ", 0.1f, 3.0f);
        int bonifAzar = ConsoleHelper.pedirEntero
                ("Bonificación de ataque por suerte ( 0 - 20 ): ", 0, 20);
        clase = new Clase(nombre, bonifNivel, bonifExp, bonifVida, bonifAzar);
        try {
            servicio.crearClase(clase);
            System.out.println("Nueva clase registrada.");
        } catch (SQLException e) {
            System.out.println("Error al crear la clase." + e.getMessage());;
        }
    }

    public static void main(String[] args) throws SQLException {
        boolean salir = false;
        while (!salir) {
            int respuesta = ConsoleHelper.pedirEntero("""
                    === RPG MANAGER ===
                    1. Crear personaje
                    2. Listar personajes
                    3. Combatir
                    4. Listar Batallas
                    5. Crear clase
                    0. Salir
                    Selecciona opcion:\s
                    """);
            switch (respuesta) {
                case 1 -> crearPersonaje();
                case 2 -> listarPersonajesApp();
                case 3 -> combatir();
                case 4 -> listarBatallasApp();
                case 5 -> crearClase();
                case 0 -> salir = true;
            }
        }

    }
}
