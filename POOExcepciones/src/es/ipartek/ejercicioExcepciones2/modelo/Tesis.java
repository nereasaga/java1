package es.ipartek.ejercicioExcepciones2.modelo;

public class Tesis extends Material{

    private String ciencia;

    public Tesis(String titulo, int anoPublicacion, String ciencia) {
        super(titulo, anoPublicacion);
        this.ciencia = ciencia;
    }

    public String getCiencia() {
        return ciencia;
    }

    public void setCiencia(String ciencia) {
        this.ciencia = ciencia;
    }

    @Override
    public String toString() {
        return String.format("""
                Tesis: 
                Título: %s
                Año publicación: %s
                Ciencia: %s
                """, this.titulo, this.anoPublicacion, this.ciencia);
    }
}
