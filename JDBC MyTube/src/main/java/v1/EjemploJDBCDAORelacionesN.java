package v1;

import dao.*;
import datasource.Database;
import modelo.Genero;
import modelo.Pelicula;
import modelo.Usuario;
import modelo.Visionado;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EjemploJDBCDAORelacionesN {
    public static void main(String[] args) {

        try(Connection con = Database.getConnection()) {
            // Obtener películas vistas por un usuario
            //Obtener usuario
            CrudDAO<Usuario> usuarioDAO = new UsuarioDAO(con);
            Usuario usuarioSeleccionado = usuarioDAO.obtener(2L);
            System.out.println(usuarioSeleccionado);
            // Obtener visionados del usuario seleccionado
            VisionadoDAO visionadoDAO = new VisionadoDAO(con);
            List<Visionado> visionados = new ArrayList<>();
            visionadoDAO.listarPorUsuario(usuarioSeleccionado.getId());
            visionados.forEach(System.out::println);
            // Obtener películas vistas por el usuario
            visionados.stream().map(v -> v.getPelicula()).forEach(System.out::println);

            CrudDAO<Genero> generosDAO = new GeneroDAO(con);
            Genero generoSeleccionado = generosDAO.obtener(1L);

            PeliculaDAO peliculasDAO = new PeliculaDAO(con);
            List<Pelicula> peliculas = peliculasDAO.listarPorGenero(generoSeleccionado.getId());
            peliculas.forEach(System.out::println);


        } catch (SQLException e) {
            System.out.println("Codigo de error: " + e.getErrorCode());
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("Estado SQL" + e.getSQLState());
        }

    }
}
