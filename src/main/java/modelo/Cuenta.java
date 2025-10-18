package modelo;

import java.time.LocalDate;

public abstract class Cuenta {
    protected String numero;
    protected String dueno;
    protected LocalDate fechaApertura;
    protected double saldo;

    public Cuenta(String numero, String dueno, LocalDate fechaApertura, double saldoInicial) {
        this.numero = numero;
        this.dueno = dueno;
        this.fechaApertura = fechaApertura;
        this.saldo = Math.max(0, saldoInicial);
    }

    // Polimorfismo
    public abstract boolean retirar(double valor);
    // Sobrecarga: con motivo
    public boolean retirar(double valor, String motivo) {
        return retirar(valor);
    }

    // Polimorfismo
    public void consignar(double valor) {
        if (valor > 0) saldo += valor;
    }
    // Sobrecarga: con referencia (ej: consignación por cajero, oficina, etc.)
    public void consignar(double valor, String referencia) {
        consignar(valor);
    }

    public double getSaldo() { return saldo; }

    public String imprimirDatos() {
        return String.format("Cuenta %s de %s, apertura: %s, saldo: %.2f",
                numero, dueno, fechaApertura.toString(), saldo);
    }

    public String getNumero() { return numero; }
    public String getDueno() { return dueno; }
    public LocalDate getFechaApertura() { return fechaApertura; }
}
