package v1;

import dao.CrudDAO;
import dao.GeneroDAO;
import dao.PeliculaDAO;
import datasource.Database;
import modelo.Genero;
import modelo.Pelicula;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class EjemploJDBCRelaciones {
    public static void main(String[] args) {

        try(Connection con = Database.getConnection()) {
            CrudDAO<Pelicula> peliculaDAO = new PeliculaDAO(con);
            CrudDAO<Genero> generoDAO = new GeneroDAO(con);
            // Obtener un género
            Genero generoSeleccionado = generoDAO.obtener(1L);
            // Crear película
            Pelicula nueva = new Pelicula("Peli", generoSeleccionado, false, 1992);
            // Insertar película
            peliculaDAO.alta(nueva);

            System.out.println("Listado de películas: ");
            List<Pelicula> peliculas = peliculaDAO.listar();
            peliculas.forEach(System.out::println);

            peliculas.stream().map(p -> p.getTitulo() + " " + p.getGenero().getNombre()).forEach(System.out::println);



        } catch (SQLException e) {
            System.out.println("Codigo de error: " + e.getErrorCode());
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("Estado SQL: " + e.getSQLState());
        }


    }
}
