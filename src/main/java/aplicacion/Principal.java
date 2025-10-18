package aplicacion;

import controlador.ControladorBanco;
import modelo.Cuenta;
import java.time.LocalDate;
import vista.VistaConsola;

public class Principal {
    public static void main(String[] args) {
        VistaConsola vista = new VistaConsola();
        ControladorBanco ctrl = new ControladorBanco();

        vista.mostrar("=== Punto 3 - Banco (MVC, interactivo) ===");
        boolean salir = false;
        while(!salir){
            vista.mostrar("\nMenú:");
            vista.mostrar("1. Crear cuenta de Ahorros");
            vista.mostrar("2. Crear cuenta Corriente (con sobregiro)");
            vista.mostrar("3. Consignar");
            vista.mostrar("4. Retirar");
            vista.mostrar("5. Imprimir datos de la cuenta");
            vista.mostrar("6. Consultar saldo");
            vista.mostrar("0. Salir");
            int op = vista.pedirEntero("Elige: ");

            switch(op){
                case 1 -> {
                    String num = vista.pedirTexto("Número de cuenta: ");
                    String nom = vista.pedirTexto("Nombre del dueño: ");
                    int d = vista.pedirEntero("Día apertura: ");
                    int m = vista.pedirEntero("Mes apertura: ");
                    int a = vista.pedirEntero("Año apertura: ");
                    double saldo = vista.pedirDouble("Saldo inicial: ");
                    ctrl.crearAhorros(num, nom, LocalDate.of(a, m, d), saldo);
                    vista.mostrar("Cuenta de Ahorros creada.");
                }
                case 2 -> {
                    String num = vista.pedirTexto("Número de cuenta: ");
                    String nom = vista.pedirTexto("Nombre del dueño: ");
                    int d = vista.pedirEntero("Día apertura: ");
                    int m = vista.pedirEntero("Mes apertura: ");
                    int a = vista.pedirEntero("Año apertura: ");
                    double saldo = vista.pedirDouble("Saldo inicial: ");
                    double cupo = vista.pedirDouble("Cupo de sobregiro: ");
                    ctrl.crearCorriente(num, nom, LocalDate.of(a, m, d), saldo, cupo);
                    vista.mostrar("Cuenta Corriente creada.");
                }
                case 3 -> {
                    String num = vista.pedirTexto("Número de cuenta: ");
                    double val = vista.pedirDouble("Valor a consignar: ");
                    int modo = vista.pedirEntero("1) Consignar simple  2) Consignar con referencia: ");
                    boolean ok = (modo==1) ? ctrl.consignar(num, val) : ctrl.consignar(num, val, "ref");
                    vista.mostrar(ok ? "Consignación exitosa." : "No se pudo consignar.");
                }
                case 4 -> {
                    String num = vista.pedirTexto("Número de cuenta: ");
                    double val = vista.pedirDouble("Valor a retirar: ");
                    int modo = vista.pedirEntero("1) Retiro simple  2) Retiro con motivo: ");
                    boolean ok = (modo==1) ? ctrl.retirar(num, val) : ctrl.retirar(num, val, "motivo");
                    vista.mostrar(ok ? "Retiro exitoso." : "No se pudo retirar.");
                }
                case 5 -> {
                    String num = vista.pedirTexto("Número de cuenta: ");
                    vista.mostrar(ctrl.imprimirDatos(num));
                }
                case 6 -> {
                    String num = vista.pedirTexto("Número de cuenta: ");
                    double s = ctrl.saldo(num);
                    vista.mostrar(Double.isNaN(s) ? "Cuenta no encontrada" : ("Saldo: " + String.format("%.2f", s)));
                }
                case 0 -> salir = true;
                default -> vista.mostrar("Opción inválida.");
            }
        }
        vista.mostrar("Fin del programa.");
    }
}
