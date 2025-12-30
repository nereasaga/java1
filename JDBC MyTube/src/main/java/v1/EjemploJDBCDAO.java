package v1;

import dao.CrudDAO;
import dao.UsuarioDAO;
import datasource.Database;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class EjemploJDBCDAO {

    public static void main(String[] args) {







        // Coleccion lista para usuarios
        List<Usuario> usuariosRegistrados;
        try( Connection con = Database.getConnection()) {
            // Obtengo objeto DAO
            CrudDAO<Usuario> usuariosDAO = new UsuarioDAO(con);
            /* Nuevo usuario
            Usuario nuevo = new Usuario(
                    "12358888X",
                    "Pepe",
                    LocalDate.of(2000,1,14),
                    "none@none.com");
            usuariosDAO.alta(nuevo);
            */

            /*
            // Obtengo lista de usuarios
            usuariosRegistrados = usuariosDAO.listar();
            // Muestro lista de usuarios
            usuariosRegistrados.forEach(System.out::println);
             */

            // Obtengo usuario con id = 8
            /*
            Usuario usuario = usuariosDAO.obtener(8L);
            System.out.println(usuario);
            // Le cambio el nombre
            usuario.setNombre("Periquito");
            usuario.setMail("none@none2.com");
            // Lo actualizo en la BD
            usuariosDAO.actualizar(usuario);
            System.out.println("actualizado");
             */

            // Obtengo usuario con id = 8
            Usuario usuarioEliminar = usuariosDAO.obtener(8L);
            // Elimino usuario obtenido
            usuariosDAO.eliminar(usuarioEliminar);
            // Listo los usuarios resultantes
            usuariosRegistrados = usuariosDAO.listar();
            usuariosRegistrados.forEach(System.out::println);


        } catch ( SQLException ex ) {
            System.out.println("Codigo de error: " + ex.getErrorCode());
            System.out.println("Mensaje: " + ex.getMessage());
            System.out.println("Estado SQL" + ex.getSQLState());
        }

    }

}
