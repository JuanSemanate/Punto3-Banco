package modelo;

import java.time.LocalDate;

public class Corriente extends Cuenta {
    private double cupoSobregiro;

    public Corriente(String numero, String dueno, LocalDate fechaApertura, double saldoInicial, double cupoSobregiro) {
        super(numero, dueno, fechaApertura, saldoInicial);
        this.cupoSobregiro = Math.max(0, cupoSobregiro);
    }

    public double getCupoSobregiro() { return cupoSobregiro; }

    // Puede retirar hasta saldo + cupoSobregiro
    @Override
    public boolean retirar(double valor) {
        if (valor <= 0) return false;
        if (valor <= saldo + cupoSobregiro) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    @Override
    public String imprimirDatos() {
        return "Cuenta Corriente -> " + super.imprimirDatos() + String.format(" (cupo sobregiro: %.2f)", cupoSobregiro);
    }
}
