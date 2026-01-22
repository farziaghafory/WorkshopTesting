package es.fplumara.dam1.workshoptesting.auth;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    UserAccountRepository repository;

    @Mock
    PasswordHasher hasher;

    @InjectMocks
    AuthService authService;

    @Nested
    @DisplayName("Cuando el usuario NO existe")
    class UsuarioInexistente {

        @Test
        @DisplayName("Debe denegar el acceso")
        void accesoDenegado() {
            when(repository.findByEmail("test@mail.com"))
                    .thenReturn(Optional.empty());

            boolean result = authService.login("test@mail.com", "1234");

            assertFalse(result);
        }
    }

    @Nested
    @DisplayName("Cuando el usuario está INACTIVO")
    class UsuarioInactivo {

        @Test
        @DisplayName("Debe denegar el acceso")
        void accesoDenegado() {
            UserAccount user = new UserAccount(
                    "test@mail.com",
                    "HASH",
                    false
            );

            when(repository.findByEmail("test@mail.com"))
                    .thenReturn(Optional.of(user));

            boolean result = authService.login("test@mail.com", "1234");

            assertFalse(result);
        }
    }
}
