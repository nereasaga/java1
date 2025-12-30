package modelo;

import java.util.Objects;
import java.util.Random;

public class Personaje {

    private long id;
    private String nombre;
    private Clase clase;
    private int nivel;
    private int experiencia;
    private int vida;

    public Personaje() {}

    public Personaje(long id, String nombre, Clase clase, int nivel, int experiencia, int vida) {
        this.id = id;
        this.nombre = nombre;
        this.clase = clase;
        this.nivel = nivel;
        this.experiencia = experiencia;
        this.vida = vida;
    }

    public Personaje(String nombre, Clase clase) {
        this.nombre = nombre;
        this.clase = clase;
        this.nivel = 1;
        this.experiencia = 0;
        this.vida = 100;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Clase getClase() {
        return clase;
    }

    public void setClase(Clase clase) {
        this.clase = clase;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel() {
        this.nivel = 0;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia() {
        this.experiencia = 0;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    public int getVida() {
        return vida;
    }

    public void setVida() {
        this.vida = 100;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public void pierdeVida(int dano) {
        if (dano > this.vida) {
            this.vida = 0;
        } else {
            this.vida -= dano;
        }
    }

    public void subirExperiencia(int experiencia) {
        this.experiencia += experiencia;
        if (this.experiencia >= (100 + (this.nivel * 5))) {
            this.experiencia -= 100 + (this.nivel * 5);
            this.nivel += 1;
        }
    }

    public boolean estaMuerto() {
        return this.vida == 0;
    }

    public float obtenerBonus() {
        String clase = this.clase.getNombre().toLowerCase();
        Random random = new Random();
        float bonificacionClase = (this.clase.getBonificacionNivel() * this.nivel)
                + (this.clase.getBonificacionExp() * this.experiencia)
                + (this.clase.getBonificacionVida() * this.vida)
                + random.nextInt(0, this.clase.getBonificacionAzar());

        return bonificacionClase;

        /*return switch( clase ) {
            case "guerrero" -> this.nivel * 3;
            case "mago" -> this.experiencia/5;
            case "arquero" -> random.nextInt(21);
            case "paladín" -> this.vida / 10;
            default -> 0;
        };*/

        /*
        switch (clase) {
            case "guerrero":
                return this.nivel*3;
                break;
            case "mago":
                return this.experiencia/5;
                break;
            case "arquero":
                return random.nextFloat(0, 20+1);
                break;
            case "paladín":
                return this.vida / 10;
                break;
            default:
                return 0;
        }

         */


/*        if (this.clase.getNombre().equalsIgnoreCase("guerrero") ) {
            return this.nivel*3;
        } else if (this.clase.getNombre().equalsIgnoreCase("mago") ) {
            return this.experiencia/5;
        } else if (this.clase.getNombre().equalsIgnoreCase("arquero") ) {
            Random random = new Random();
            return random.nextFloat(0, 20+1);
        } else if (this.clase.getNombre().equalsIgnoreCase("paladín") ) {
            return this.vida / 10;
        } else {
            return 0;
        }*/

    }

    public float calcularAtaque() {
        Random random = new Random();
        float bonusSuerte = random.nextFloat(0, 15+0.01f);
        float puntosAtaque = ( this.nivel * 10 ) + ( this.vida / 5 ) + ( this.obtenerBonus() ) + ( bonusSuerte );
        return puntosAtaque;
    }

    @Override
    public String toString() {
        return String.format("#%d %s [%s] - Nivel %d (EXP %d, Vida %d)\n",
                id, nombre, clase.getNombre(), nivel, experiencia, vida);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Personaje personaje)) return false;
        return id == personaje.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
