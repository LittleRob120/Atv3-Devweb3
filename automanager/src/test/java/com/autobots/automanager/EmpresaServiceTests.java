import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.autobots.automanager.entidades.Empresa;
import com.autobots.automanager.exceptions.ResourceNotFoundException;
import com.autobots.automanager.repositorios.EmpresaRepositorio;
import com.autobots.automanager.services.EmpresaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

class EmpresaServiceTests {

    @InjectMocks
    private EmpresaService empresaService;

    @Mock
    private EmpresaRepositorio empresaRepositorio;

    private Empresa empresa;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        empresa = new Empresa();
        empresa.setId(1L);
        empresa.setNome("Empresa Teste");
    }

    @Test
    void testFindById_Success() {
        when(empresaRepositorio.findById(1L)).thenReturn(Optional.of(empresa));

        Empresa found = empresaService.findById(1L);

        assertNotNull(found);
        assertEquals("Empresa Teste", found.getNome());
    }

    @Test
    void testFindById_NotFound() {
        when(empresaRepositorio.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            empresaService.findById(1L);
        });
    }

    @Test
    void testSave_Success() {
        when(empresaRepositorio.save(any(Empresa.class))).thenReturn(empresa);

        Empresa saved = empresaService.save(empresa);

        assertNotNull(saved);
        assertEquals("Empresa Teste", saved.getNome());
    }

    @Test
    void testDelete_Success() {
        doNothing().when(empresaRepositorio).deleteById(1L);

        assertDoesNotThrow(() -> {
            empresaService.delete(1L);
        });
    }
}