package es.ipartek.paqueteB;

import es.ipartek.paqueteA.ClaseA;
//import es.ipartek.paqueteA.ClaseF;

public class ClaseD {

    public void metodoDPublico() {

        ClaseA obj = new ClaseA();

        // PARA OBJETOS DE CLASES DE OTROS PAQUETES SOLO TENGO ACCESO A LOS MIMEBROS
        // QUE SON PUBLICOS

        obj.metodoAPublico();
        // obj.metodoAPrivado();    // NO ACCESO A MIEMBROS PRIVADOS
        //obj.metodoAProtegido();     // NO ACCESO A MIEMBROS PROTEGIDOS
        //obj.metodoADefault();       // NO ACCESO A MIEMBROS DEFAULT


        // NO HA ACCESO A CLASES CON VISIBILIDAD DEFAULT FUERA DEL PAQUETE
        // ClaseF obj = new ClaseF();


    }

}
