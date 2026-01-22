package es.fplumara.dam1.workshoptesting.core.util;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SingletonCacheTest {

    @Test
    void getInstanceDevuelveLaMismaReferencia() {
        // Arrange
        SingletonCache c1 = SingletonCache.getInstance();
        SingletonCache c2 = SingletonCache.getInstance();

        // Act + Assert
        assertSame(c1, c2);
    }

    @Test
    void dosObjetosDistintosNoSonLaMismaReferencia() {
        // Arrange
        Object o1 = new Object();
        Object o2 = new Object();

        // Act + Assert
        assertNotSame(o1, o2);
    }
}

