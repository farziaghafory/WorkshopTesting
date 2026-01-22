package es.fplumara.dam1.workshoptesting.core.validation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class RangeValidatorTest {

    private RangeValidator validator;

    @BeforeEach// sometimes BeforeAll works too
    void setUp() {
        validator = new RangeValidator();
    }

    @ParameterizedTest
    @DisplayName("Edad válida dentro del rango 0-120")
    @CsvSource({
            "0, true",
            "18, true",
            "120, true",
            "-1, false",
            "121, false",
            "200, false"
    })
    void validarEdad(int age, boolean expected) {
        boolean result = validator.isValidAge(age);

        if (expected) {
            assertTrue(result);
        } else {
            assertFalse(result);
        }
    }
}
