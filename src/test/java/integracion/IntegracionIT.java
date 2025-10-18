package integracion;

import controlador.ControladorBanco;
import modelo.Cuenta;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class IntegracionIT {

    @Test
    void flujoBasicoAhorros() {
        ControladorBanco ctrl = new ControladorBanco();
        Cuenta c = ctrl.crearAhorros("010", "Diana", LocalDate.of(2024,5,20), 100.0);
        ctrl.consignar("010", 50.0);
        assertTrue(ctrl.retirar("010", 120.0)); // 150 >= 120
        assertEquals(30.0, ctrl.saldo("010"), 1e-9);
    }

    @Test
    void flujoBasicoCorrienteConSobregiro() {
        ControladorBanco ctrl = new ControladorBanco();
        Cuenta c = ctrl.crearCorriente("011", "Ernesto", LocalDate.of(2024,5,20), 0.0, 100.0);
        assertTrue(ctrl.retirar("011", 80.0)); // usa sobregiro
        assertEquals(-80.0, ctrl.saldo("011"), 1e-9);
        assertFalse(ctrl.retirar("011", 30.0 + 1e-9 + 20.0)); // excede el cupo restante (100-80=20)
    }
}
