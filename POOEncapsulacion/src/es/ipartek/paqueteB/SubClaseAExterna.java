package es.ipartek.paqueteB;

import es.ipartek.paqueteA.ClaseA;

public class SubClaseAExterna extends ClaseA {

    public void metodoSubClaseAPublico() {

        // SUBCLASES DE OTRO PAQUETE SOLO TENEMOS ACCESO A LOS MIEMBROS HEREDADOS
        // QUE SON PUBLICOS Y PROTEGIDOS, PERO NO DEFAULT / PRIVADO

        this.metodoAPublico();
        this.metodoAProtegido();
        this.atributoAProtegido = "";
        // this.atributoAPrivado = "";  NO ACCESO A MIEMBRO PRIVADO
        // this.metodoADefault(); NO ACCESO A MIEMBROS DEFAULT


    }

}
