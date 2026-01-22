package es.fplumara.dam1.workshoptesting.core.util;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TextUtilsTest {

    @Test
    void normalizacionDeTexto() {
        assertAll(
                () -> assertNull(TextUtils.normalize(null)),
                () -> assertEquals("hola", TextUtils.normalize("Hola")),
                () -> assertEquals("hola", TextUtils.normalize("  Hola  ")));
    }
}
