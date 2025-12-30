package es.ipartek.paqueteA;

public class ClaseA {

    // Atributos
    private String atributoAPrivado;
    public String atributoAPublico;
    protected String atributoAProtegido;
    String atributoADefault;

    // Metodos
    private void metodoAPrivado() {
        // TENGO ACCESO A TODOS LOS MIEMBROS DE LA CLASE
        // INDEPENDIENTEMENTE DEL MODIFICADOR DE VISIBILIDAD
        this.atributoAPrivado = "";
        this.atributoAPublico = "";
        this.atributoAProtegido = "";
        this.atributoADefault = "";
    }

    public void metodoAPublico() {

    }

    protected void metodoAProtegido() {

    }

    void metodoADefault() {

    }
}
