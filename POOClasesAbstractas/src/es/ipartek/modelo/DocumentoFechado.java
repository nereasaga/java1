package es.ipartek.modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Subclase de Documento.
// Esta clase TAMBIEN implementa el interfaz IImprimible al heredar el metodo imprimir()
public class DocumentoFechado extends Documento {

    protected LocalDate fechado;

    public DocumentoFechado(String cabecera, String cuerpo, String pie) {
        super(cabecera, cuerpo, pie);
        this.fechado = LocalDate.now();
    }

    // Redefinicion del metodo imprimir() heredado de la clase base Documento
    @Override
    public void imprimir() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        super.imprimir();
        System.out.println("Documento fechado: " + formato.format(this.fechado) );
    }
}
