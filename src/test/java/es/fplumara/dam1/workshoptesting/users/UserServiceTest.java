package es.fplumara.dam1.workshoptesting.users;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository repo;

    @Mock
    EmailSender emailSender;

    @Mock
    Clock clock;

    @InjectMocks
    UserService service;

    @Test
    void emailDebeNormalizarseAntesDeUsarse() {
        when(repo.existsByEmail(anyString())).thenReturn(false);

        User user = service.register(" A@B.COM ");

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        verify(repo).existsByEmail(eq("a@b.com"));
        verify(repo).save(captor.capture());
        verify(emailSender).sendWelcomeEmail(eq("a@b.com"));

        User saved = captor.getValue();

        assertAll(
                () -> assertEquals("a@b.com", saved.email()),
                () -> assertTrue(saved.active()),
                () -> assertNotNull(saved.id())
        );
    }
}

