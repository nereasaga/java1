package es.ipartek.EjercicioGenericos2;

import es.ipartek.EjercicioGenericos2.modelo.*;

public class App {
    public static void main(String[] args) {

        Bolsa<Fruta> bolsaFruta = new Bolsa<Fruta>();
        try {
            bolsaFruta.agregar(new Fruta("Naranja", 0.30, 0.3, "naranja"));
            bolsaFruta.agregar(new Fruta("Pomelo", 0.40, 0.4, "naranja"));
            bolsaFruta.agregar(new Fruta("Plátano", 0.20, 0.15, "amarillo"));
        } catch (PesoException e) {
            System.out.println(e.getMessage());
        } catch (CapacidadException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(bolsaFruta.calcularPeso());
        System.out.println(bolsaFruta.calcularImporte());
        System.out.println(bolsaFruta.obtenerMasCaro().getNombre());
        System.out.println(bolsaFruta.obtenerMasPesado().getNombre());


        Bolsa<Limpieza> bolsaLimpieza = new Bolsa<Limpieza>();
        try {
            bolsaLimpieza.agregar(new Limpieza("Limpito", 30, "lejía", 15));
            bolsaLimpieza.agregar(new Limpieza("Superlimpio", 20, "lavavajillas", 15));
        } catch (PesoException e) {
            System.out.println(e.getMessage());
        } catch (CapacidadException e) {
            System.out.println(e.getMessage());
        }
    }
}
