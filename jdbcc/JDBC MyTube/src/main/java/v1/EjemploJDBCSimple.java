package v1;

import datasource.Database;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EjemploJDBCSimple {

    public static void listarClientes() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try( Connection con = Database.getConnection()) {
            // Indicamos la SQL
            String sql = "SELECT idusuario, dni, nombre, nacimiento, mail FROM usuarios";
            // Preparamos la sentencia SQL
            Statement st = con.createStatement();
            // Ejecutamos la sentencia SQL
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                long id = rs.getLong("idusuario");
                String dni = rs.getString("dni");
                String nombre = rs.getString("nombre");
                LocalDate nacimiento = rs.getDate("nacimiento").toLocalDate();
                String mail = rs.getString("mail");
                System.out.printf("%d %s %s %s %s\n",
                        id, dni, nombre, nacimiento.format(format), mail);
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public static Long insertarCliente(String dni, String nombre, LocalDate nacimiento, String mail ) {
        Long id = null;
        try( Connection con = Database.getConnection()) {
            // Creado query
            String sql = "INSERT INTO usuarios( dni, nombre, nacimiento, mail ) VALUES ( ?, ?, ?, ? )";
            // Parametros
            PreparedStatement pst = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            pst.setString(1, dni );
            pst.setString(2, nombre);
            pst.setDate(3, Date.valueOf(nacimiento));
            pst.setString(4, mail);
            // Ejecutamos la SQL insercion/borrado/actualizacion
            pst.executeUpdate();
            // Recuperacion de la ID del registro insertado
            ResultSet rs = pst.getGeneratedKeys();
            if ( rs.next() ) {
                id = rs.getLong(1);
                System.out.println("ID: " + id);
            }
        } catch ( SQLException ex ) {
            System.out.println(ex.getMessage());
        }
        return id;
    }







    public static void main(String[] args) {
        /*
        try {
            Connection conexion = Database.getConnection();
            System.out.println("Conexion abierta");
            conexion.close();
            System.out.println("Conexion cerrada");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
         */

        /*
        long id = insertarCliente("12345678X",
                "Mario",
                LocalDate.of(1972,11,10), "mario@gmail.com");
        System.out.println(id);
*/
        listarClientes();


    }


}
