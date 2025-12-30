package v1;

import dao.*;
import datasource.Database;
import modelo.Genero;
import modelo.Pelicula;
import modelo.Usuario;
import modelo.Visionado;

import javax.xml.crypto.Data;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class EjemploJDBCDAORelacionesN {

    public static void main(String[] args) {
        try( Connection con = Database.getConnection()) {

            /*
            // OBTENER PELICULAS VISTAS POR UN USUARIO
            CrudDAO<Usuario> usuariosDAO = new UsuarioDAO(con);
            VisionadoDAO visionadosDAO = new VisionadoDAO(con);
            // Obtenemos el usuario
            Usuario usuario_seleccionado = usuariosDAO.obtener(2L);
            System.out.println(usuario_seleccionado);
            // Obtener los visionados del usuario seleccionado
            List<Visionado> visionados = visionadosDAO.listarPorUsuario(usuario_seleccionado.getId());
            // Muestro las peliculas vistas por el usuario
            visionados.stream().map(Visionado::getPelicula).forEach(System.out::println);
            */

            // OBTENER TODAS LAS PELICULAS DE UN DETERMINADO GENERO
            // Obtenemos el genero
            CrudDAO<Genero> generosDAO = new GeneroDAO(con);
            Genero generoSeleccionado = generosDAO.obtener(1L);
            System.out.println(generoSeleccionado);
            // Obtener el listado de peliculas del genero seleccionado
            CrudPeliculaDAO peliculasDAO = new PeliculaDAO(con);
            List<Pelicula> peliculas = peliculasDAO.listarPorGenero(generoSeleccionado.getId());
            peliculas.forEach(System.out::println);



        } catch ( SQLException ex ) {
            System.out.println("Codigo de error: " + ex.getErrorCode());
            System.out.println("Mensaje: " + ex.getMessage());
            System.out.println("Estado SQL" + ex.getSQLState());
        }

    }




}
