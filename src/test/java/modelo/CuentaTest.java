package modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class CuentaTest {

    @Test
    void retiroEnAhorrosSinSaldoNoPasa() {
        Ahorros c = new Ahorros("001","Ana", LocalDate.of(2024,1,1), 100.0);
        assertTrue(c.retirar(60.0));
        assertFalse(c.retirar(50.1)); // quedaban 40.0
    }

    @Test
    void retiroEnCorrienteUsaSobregiro() {
        Corriente c = new Corriente("002","Bob", LocalDate.of(2024,1,1), 50.0, 100.0);
        assertTrue(c.retirar(120.0)); // 50 + 100 >= 120
        assertFalse(c.retirar(200.0)); // excede sobregiro
    }

    @Test
    void consignacionSumaSaldo() {
        Ahorros c = new Ahorros("003","Cata", LocalDate.of(2024,1,1), 0.0);
        c.consignar(200.0);
        assertEquals(200.0, c.getSaldo(), 1e-9);
    }
}
