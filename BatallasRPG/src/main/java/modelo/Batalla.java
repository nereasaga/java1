package modelo;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Batalla {

    private long id;
    private Personaje atacante;
    private Personaje defensor;
    private Personaje vencedor;
    private LocalDateTime fecha;
    private String resumen;

    public Batalla() {}

    public Batalla(long id, Personaje atacante, Personaje defensor, Personaje vencedor, LocalDateTime fecha, String resumen) {
        this.id = id;
        this.atacante = atacante;
        this.defensor = defensor;
        this.vencedor = vencedor;
        this.fecha = fecha;
        this.resumen = resumen;
    }

    public Batalla(Personaje atacante, Personaje defensor, Personaje vencedor) {
        this.atacante = atacante;
        this.defensor = defensor;
        this.vencedor = vencedor;
        this.fecha = LocalDateTime.now();
        this.resumen = " ";
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Personaje getAtacante() {
        return atacante;
    }

    public void setAtacante(Personaje atacante) {
        this.atacante = atacante;
    }

    public Personaje getDefensor() {
        return defensor;
    }

    public void setDefensor(Personaje defensor) {
        this.defensor = defensor;
    }

    public Personaje getVencedor() {
        return vencedor;
    }

    public void setVencedor(Personaje vencedor) {
        this.vencedor = vencedor;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format("#%d El ( %s ) Combate %s VS %s Vencedor %s. %s\n", id, fecha.format(formatter),
                atacante.getNombre(), defensor.getNombre(), vencedor.getNombre(), resumen);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Batalla batalla)) return false;
        return id == batalla.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
