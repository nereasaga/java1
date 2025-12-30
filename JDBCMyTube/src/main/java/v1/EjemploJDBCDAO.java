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
        // Colección lista para usuarios
        List<Usuario> usuariosRegistrados;

        try (Connection con = Database.getConnection()) {
            // Obtener objeto DAO
            CrudDAO<Usuario> usuariosDAO = new UsuarioDAO(con);

            // Nuevo usuario
/*            Usuario nuevo = new Usuario(
                    "1234678U",
                    "Pipi",
                    LocalDate.of(1994, 9, 12),
                    "pipi@pipi.com");
            usuariosDAO.alta(nuevo);*/

            // Obtener lista de usuarios
            usuariosRegistrados = usuariosDAO.listar();
            // Mostrar lista de usuarios
            // usuariosRegistrados.forEach(System.out::println);

/*            // Obtener usuario con id 6
            Usuario usuario6 = usuariosDAO.obtener(6L);
            System.out.println(usuario6);
            // Cambiar nombre a usuario con id &
            usuario6.setNombre("Periquito");
            usuario6.setMail("periquito@pipi.com");
            // Actualizar en BD
            usuariosDAO.actualizar(usuario6);
            System.out.println(usuario6);*/

            // Obtener usuario id = 4
            Usuario usuario4 = usuariosDAO.obtener(4L);
            // Eliminar usuario obtenido
            usuariosDAO.eliminar(usuario4);
            // Listar usuarios resultantes
            usuariosRegistrados = usuariosDAO.listar();
            usuariosRegistrados.forEach(System.out::println);


        } catch (SQLException e) {
            System.out.println("Codigo de error: " + e.getErrorCode());
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("Estado SQL: " + e.getSQLState());
        }


    }
}
