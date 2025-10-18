package controlador;

import modelo.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class ControladorBanco {
    private final Map<String, Cuenta> cuentas = new HashMap<>();

    public Cuenta crearAhorros(String numero, String dueno, LocalDate fecha, double saldoInicial) {
        Cuenta c = new Ahorros(numero, dueno, fecha, saldoInicial);
        cuentas.put(numero, c);
        return c;
    }

    public Cuenta crearCorriente(String numero, String dueno, LocalDate fecha, double saldoInicial, double cupo) {
        Cuenta c = new Corriente(numero, dueno, fecha, saldoInicial, cupo);
        cuentas.put(numero, c);
        return c;
    }

    public boolean consignar(String numero, double valor) {
        Cuenta c = cuentas.get(numero);
        if (c == null) return false;
        c.consignar(valor);
        return true;
    }

    public boolean consignar(String numero, double valor, String ref) {
        Cuenta c = cuentas.get(numero);
        if (c == null) return false;
        c.consignar(valor, ref);
        return true;
    }

    public boolean retirar(String numero, double valor) {
        Cuenta c = cuentas.get(numero);
        if (c == null) return false;
        return c.retirar(valor);
    }

    public boolean retirar(String numero, double valor, String motivo) {
        Cuenta c = cuentas.get(numero);
        if (c == null) return false;
        return c.retirar(valor, motivo);
    }

    public double saldo(String numero) {
        Cuenta c = cuentas.get(numero);
        return c == null ? Double.NaN : c.getSaldo();
    }

    public String imprimirDatos(String numero) {
        Cuenta c = cuentas.get(numero);
        return c == null ? "Cuenta no encontrada" : c.imprimirDatos();
    }
}
