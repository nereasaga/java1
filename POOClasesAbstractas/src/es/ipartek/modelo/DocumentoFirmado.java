package es.ipartek.modelo;

// Subclase de Documento.
// Esta clase TAMBIEN implementa el interfaz IImprimible al heredar el metodo imprimir()
public class DocumentoFirmado extends Documento {

    protected String firma;

    public DocumentoFirmado(String cabecera, String cuerpo, String pie, String firma) {
        super(cabecera, cuerpo, pie);
        this.firma = firma;
    }

    public String getFirma() {
        return firma;
    }

    // Redefinicion del metodo imprimir() heredado de la clase base Documento
    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Firma: " + this.firma);
    }
}
