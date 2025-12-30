package es.ipartek.paqueteA;

public class ClaseC {

    public void metodoCPublico() {

        ClaseA obj = new ClaseA();

        // DESDE OTRA CLASE PODEMOS ACCEDER A LOS MIEMBROS PUBLICOS,
        // PROTEGIDOS Y DEFAULT DE UN OBJETO

        obj.metodoAPublico();
        // obj.metodoAPrivado();    NO TENGO ACCESO A MIEMBROS PRIVADOS
        obj.metodoAProtegido();
        obj.metodoADefault();

    }

}
