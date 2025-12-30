package servicio;

import dao.BatallaDAO;
import dao.ClaseDAO;
import dao.CrudDAO;
import dao.PersonajeDAO;
import datasource.Database;
import modelo.Batalla;
import modelo.Clase;
import modelo.Personaje;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServicioImpl implements Servicio{
    @Override
    public void crearPersonaje(Personaje personaje) throws SQLException {
        try(Connection con = Database.getConnection()) {
            CrudDAO<Personaje> personajeDAO = new PersonajeDAO(con);
            personajeDAO.insertar(personaje);

        }
    }

    @Override
    public List<Clase> listarClases() throws SQLException {
        List<Clase> clases = new ArrayList<>();
        try(Connection con = Database.getConnection()) {
            CrudDAO<Clase> claseDAO = new ClaseDAO(con);
            clases = claseDAO.listar();
        }
        return clases;
    }

    @Override
    public List<Personaje> listarPersonajes() throws SQLException {
        List<Personaje> personajes = new ArrayList<>();
        try(Connection con = Database.getConnection()) {
            CrudDAO<Personaje> personajeDAO = new PersonajeDAO(con);
            personajes = personajeDAO.listar();
        }
        return personajes;
    }

    @Override
    public Personaje obtenerPersonaje(long id) throws SQLException {
        Personaje personaje = null;
        try(Connection con = Database.getConnection()) {
            CrudDAO<Personaje> personajeDAO = new PersonajeDAO(con);
            personaje = personajeDAO.obtener(id);
        }
        return personaje;
    }

    @Override
    public List<Batalla> listarBatallas() throws SQLException {
        List<Batalla> batallas = new ArrayList<>();
        try(Connection con = Database.getConnection()) {
            CrudDAO<Batalla> batallaDAO = new BatallaDAO(con);
            batallas = batallaDAO.listar();
        }
        return batallas;
    }

    @Override
    public Batalla combatePersonaje(Personaje atacante, Personaje defensor, Personaje vencedor) throws SQLException {
        Batalla batalla = null;
        try(Connection con = Database.getConnection()) {
            CrudDAO<Batalla> batallaDAO = new BatallaDAO(con);
            CrudDAO<Personaje> personajeDAO = new PersonajeDAO(con);
            try {
                if (con.getAutoCommit()) con.setAutoCommit(false);
                batalla = new Batalla(atacante, defensor, vencedor);
                // Añadir resumen si muerto
                if (atacante.estaMuerto()) {
                    batalla.setResumen(atacante.getNombre() + " ha muerto.");
                } else if (defensor.estaMuerto()) {
                    batalla.setResumen(defensor.getNombre() + " ha muerto.");
                }
                batallaDAO.insertar(batalla);
                // Actualizar personajes
                personajeDAO.actualizar(atacante);
                personajeDAO.actualizar(defensor);

                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
        return batalla;
    }

    @Override
    public void crearClase(Clase clase) throws SQLException {
        try(Connection con = Database.getConnection()) {
            CrudDAO<Clase> claseDAO = new ClaseDAO(con);
            claseDAO.insertar(clase);

        }
    }
}
