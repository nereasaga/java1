package es.ipartek.poo.fundamentos.ejercicioRectangulo;

public class Rectangulo {

    /* Definir rectangulo con atributos base y altura (no negativos)
    Añadir constructor parametrizado
    Propiedades
    Métodos para obtener perímetro y area, y mostrar() datos
     */

    private float base;
    private float altura;

    public Rectangulo (float base, float altura) {
        this.setBase(base);
        this.setAltura(altura);
    }

    public void setBase(float base) {
        if (base > 0) this.base = base;
    }
    public float getBase() {
        return base;
    }
    public boolean setAltura(float altura) {        // boolean para devolver true si set ha pasado el valor
        if (altura > 0)  {
            this.altura = altura;
            return true;
        } else return false;
    }
    public float getAltura() {
        return altura;
    }
    // Métodos
    public float getArea() {
        return base*altura;
    }

    public float getPerimetro() {
        return 2*(base+altura);
    }

    public boolean isCuadrado() {
        return base == altura;
    }

    public String mostrar() {
        String mensaje = String.format("""
                Base: %.2f
                Altura: %.2f
                Area: %.2f,
                Perimetro: %.2f
                EsCuadrado: %s
                """, this.base, this.altura, getArea(), getPerimetro(), (isCuadrado())?"SI":"NO");
        return mensaje;

        // return "La base del rectángulo mide " + getBase() + "cm, y su altura es de " + getAltura() + " cm. Su perímetro es de "
        //        + getPerimetro() + " cm, su area de " + getArea() + " cm2 y " + (isCuadrado() ? "es cuadrado." : "no es cuadrado.");
    }



}
