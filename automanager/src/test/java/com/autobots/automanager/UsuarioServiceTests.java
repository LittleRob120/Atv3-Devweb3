import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.autobots.automanager.entidades.Usuario;
import com.autobots.automanager.repositorios.UsuarioRepositorio;
import com.autobots.automanager.services.UsuarioService;

import java.util.Optional;

public class UsuarioServiceTests {

    @InjectMocks
    private UsuarioService usuarioService;

    @Mock
    private UsuarioRepositorio usuarioRepositorio;

    private Usuario usuario;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("Test User");
        usuario.setEmail("test@example.com");
    }

    @Test
    public void testFindById() {
        when(usuarioRepositorio.findById(1L)).thenReturn(Optional.of(usuario));

        Usuario found = usuarioService.findById(1L);

        assertNotNull(found);
        assertEquals("Test User", found.getNome());
    }

    @Test
    public void testFindById_NotFound() {
        when(usuarioRepositorio.findById(2L)).thenReturn(Optional.empty());

        Usuario found = usuarioService.findById(2L);

        assertNull(found);
    }

    @Test
    public void testSave() {
        when(usuarioRepositorio.save(usuario)).thenReturn(usuario);

        Usuario saved = usuarioService.save(usuario);

        assertNotNull(saved);
        assertEquals("Test User", saved.getNome());
    }

    @Test
    public void testDelete() {
        doNothing().when(usuarioRepositorio).deleteById(1L);

        usuarioService.delete(1L);

        verify(usuarioRepositorio, times(1)).deleteById(1L);
    }
}