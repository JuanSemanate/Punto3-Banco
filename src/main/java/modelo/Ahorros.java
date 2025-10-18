package modelo;

import java.time.LocalDate;

public class Ahorros extends Cuenta {

    public Ahorros(String numero, String dueno, LocalDate fechaApertura, double saldoInicial) {
        super(numero, dueno, fechaApertura, saldoInicial);
    }

    // Retiro solo si hay saldo suficiente
    @Override
    public boolean retirar(double valor) {
        if (valor <= 0) return false;
        if (valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    @Override
    public String imprimirDatos() {
        return "Cuenta de Ahorros -> " + super.imprimirDatos();
    }
}
