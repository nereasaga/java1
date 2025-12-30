package es.ipartek.paqueteA;

public class SubClaseA extends ClaseA {

    public void metodoBPublico() {

        // DESDE LAS SUBCLASES PODEMOS ACCEDER
        // A LOS MIEMBROS PUBLICOS, PROTEGICOS Y DEFAULT DE LA CLASE BASE
        this.atributoAPublico = "";
        // this.atributoAPrivado = "";  NO HAY ACCESO A MIEMBROS PRIVADO
        this.atributoAProtegido = "";
        this.atributoADefault = "";
    }

}
