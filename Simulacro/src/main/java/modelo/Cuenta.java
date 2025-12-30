package modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cuenta {

    private long id;
    private String iban;
    private float saldo;
    private float interes;
    private Cliente cliente;
    private LocalDate fecha;

    public Cuenta() {}

    public Cuenta(String iban, Cliente cliente) {
        this.iban = iban;
        this.saldo = 0;
        this.interes = 0.5f;
        this.cliente = cliente;
        this.fecha = LocalDate.now();
    }

    public Cuenta(long id, String iban, float saldo, float interes, Cliente cliente, LocalDate fecha) {
        this.id = id;
        this.iban = iban;
        this.saldo = saldo;
        this.interes = interes;
        this.cliente = cliente;
        this.fecha = fecha;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public float getInteres() {
        return interes;
    }

    public void setInteres(float interes) {
        this.interes = interes;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("IBAN = %s, Saldo = %.2f, Interés = %.2f, Fecha = %s\n", iban, saldo, interes, fecha.format(formatter));
    }
}
