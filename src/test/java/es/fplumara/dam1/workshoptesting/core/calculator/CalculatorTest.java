package es.fplumara.dam1.workshoptesting.core.calculator;
import es.fplumara.dam1.workshoptesting.core.calculator.Calculator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private static Calculator calculator;

    @BeforeAll
    public static void setUp() {
        calculator = new Calculator();
    }

    @Test
    void dividirEntreCeroDebeLanzarExcepcion() {
        Calculator calculator = new Calculator();

        ArithmeticException ex = assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10, 0)
        );

        assertEquals("No se puede dividir entre cero", ex.getMessage());
    }

    @Test
    public void testAddition() {
        // Custom message in assertEquals
        int result = calculator.add(2, 3);
        assertEquals(5, result, "2 + 3 debe ser igual a 5");
    }

    @Test
    public void testSubtraction() {
        // Custom message in assertTrue
        int result = calculator.subtract(10, 4);
        assertTrue(result == 6, "10 - 4 debe ser igual a 6");
    }

    @Test
    public void testValidDivision() {
        int result = calculator.divide(10, 2);
        assertEquals(5, result, "10 / 2 debe ser igual a 5");
    }
}