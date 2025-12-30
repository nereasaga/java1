package es.ipartek;

public class Conexion {

    private String identificador;
    public String getIdentificador() {
        return identificador;
    }
    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }
    // Constructor privado
    private Conexion(String id) {
        this.identificador = id;
    }
    // Attr estático que tiene referencia a un obj de la propia clase
    private static Conexion instancia = null;
    // Método estático para obtener una única instancia de la clase
    public static Conexion obtenerConexion(String identificador) {
        // Comprueba si ya existe una instancia
        if (instancia == null) {
            // No existe instancia  -> la crea
            instancia = new Conexion(identificador);
        }
        return instancia;
    }

}
