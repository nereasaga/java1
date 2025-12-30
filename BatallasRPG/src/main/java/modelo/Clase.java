package modelo;

import java.util.Objects;

public class Clase {

    private long id;
    private String nombre;
    private float bonificacionNivel;
    private float bonificacionExp;
    private float bonificacionVida;
    private int bonificacionAzar;

    public Clase() {}

    public Clase(long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public Clase(String nombre, float bonificacionNivel, float bonificacionExp, float bonificacionVida, int bonificacionAzar) {
        this.nombre = nombre;
        this.bonificacionNivel = bonificacionNivel;
        this.bonificacionExp = bonificacionExp;
        this.bonificacionVida = bonificacionVida;
        this.bonificacionAzar = bonificacionAzar;
    }

    public Clase(String nombre) {
        this.nombre = nombre;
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

    public float getBonificacionNivel() {
        return bonificacionNivel;
    }

    public void setBonificacionNivel(float bonificacionNivel) {
        this.bonificacionNivel = bonificacionNivel;
    }

    public float getBonificacionExp() {
        return bonificacionExp;
    }

    public void setBonificacionExp(float bonificacionExp) {
        this.bonificacionExp = bonificacionExp;
    }

    public float getBonificacionVida() {
        return bonificacionVida;
    }

    public void setBonificacionVida(float bonificacionVida) {
        this.bonificacionVida = bonificacionVida;
    }

    public int getBonificacionAzar() {
        return bonificacionAzar;
    }

    public void setBonificacionAzar(int bonificacionAzar) {
        this.bonificacionAzar = bonificacionAzar;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Clase clase)) return false;
        return id == clase.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Clase{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", bonificacionNivel=" + bonificacionNivel +
                ", bonificacionExp=" + bonificacionExp +
                ", bonificacionVida=" + bonificacionVida +
                ", bonificacionAzar=" + bonificacionAzar +
                '}';
    }
}
