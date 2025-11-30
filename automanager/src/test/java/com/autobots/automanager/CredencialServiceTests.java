import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.autobots.automanager.entidades.Credencial;
import com.autobots.automanager.exceptions.ResourceNotFoundException;
import com.autobots.automanager.repositorios.CredencialRepositorio;
import com.autobots.automanager.services.CredencialService;

import java.util.Optional;

public class CredencialServiceTests {

    @InjectMocks
    private CredencialService credencialService;

    @Mock
    private CredencialRepositorio credencialRepositorio;

    private Credencial credencial;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        credencial = new Credencial();
        credencial.setId(1L);
        credencial.setUsuario("testUser");
        credencial.setSenha("testPassword");
    }

    @Test
    public void testFindById_Success() {
        when(credencialRepositorio.findById(1L)).thenReturn(Optional.of(credencial));

        Credencial found = credencialService.findById(1L);

        assertNotNull(found);
        assertEquals("testUser", found.getUsuario());
    }

    @Test
    public void testFindById_NotFound() {
        when(credencialRepositorio.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            credencialService.findById(1L);
        });
    }

    @Test
    public void testSave_Success() {
        when(credencialRepositorio.save(any(Credencial.class))).thenReturn(credencial);

        Credencial saved = credencialService.save(credencial);

        assertNotNull(saved);
        assertEquals("testUser", saved.getUsuario());
    }

    @Test
    public void testDelete_Success() {
        doNothing().when(credencialRepositorio).deleteById(1L);

        assertDoesNotThrow(() -> {
            credencialService.delete(1L);
        });

        verify(credencialRepositorio, times(1)).deleteById(1L);
    }
}