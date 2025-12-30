package es.ipartek;

public enum EstadoCivil {

    CASADO(16),
    SOLTERO(21),
    VIUDO(21),
    SEPARADO(20);

    // Atributo
    private float tasa;
    // Constructor de tipo enum se debe declarar privado
    private EstadoCivil(float tasa) {
        this.tasa = tasa;
    }
    // Propiedad
    public float getTasa() {
        return this.tasa;
    }

}
