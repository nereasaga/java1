package es.ipartek;

public class Contador {
    // Atributo y propiedades del objeto
    private String identificador;

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    // Método del objeto
    public void mostrarInformacion() {
        // Tengo acceso con this
        this.identificador = "100";
        this.setIdentificador("100");

        totalContador = 100;
        setTotalContador(1000);
    }


    // Atributo y propiedades estáticas
    private static int totalContador = 0;
    public static int getTotalContador() {
        return totalContador;
    }

    public static void setTotalContador(int valor) {
        totalContador = valor;
    }

    public static void mostrarIdentificador() {
        // No tengo acceso a miembros no estáticos de la clase ni a this.
        // Sí tengo acceso a miembros estáticos
        totalContador = 100;
        System.out.println(getTotalContador());
    }


}
