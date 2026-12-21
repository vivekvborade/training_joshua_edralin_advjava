package problem4;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.anyInt;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository repo;

    @InjectMocks
    UserService service;

    @Test
    void returnsNameWhenUserExists() {
        when(repo.findById(1)).thenReturn(Optional.of(new User(1, "Asha")));

        assertEquals("Asha", service.getUserName(1));

        verify(repo).findById(1);
    }

    @Test
    void throwsWhenUserMissing() {
        when(repo.findById(anyInt())).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.getUserName(99));

        assertEquals("No user 99", ex.getMessage());
    }
}