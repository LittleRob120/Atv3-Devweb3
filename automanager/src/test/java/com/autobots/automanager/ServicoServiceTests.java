import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.autobots.automanager.entidades.Servico;
import com.autobots.automanager.repositorios.ServicoRepositorio;
import com.autobots.automanager.services.ServicoService;

import java.util.Optional;

public class ServicoServiceTests {

    @InjectMocks
    private ServicoService servicoService;

    @Mock
    private ServicoRepositorio servicoRepositorio;

    private Servico servico;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        servico = new Servico();
        servico.setId(1L);
        servico.setNome("Servico Teste");
    }

    @Test
    public void testFindById() {
        when(servicoRepositorio.findById(1L)).thenReturn(Optional.of(servico));

        Servico foundServico = servicoService.findById(1L);

        assertNotNull(foundServico);
        assertEquals("Servico Teste", foundServico.getNome());
    }

    @Test
    public void testSaveServico() {
        when(servicoRepositorio.save(servico)).thenReturn(servico);

        Servico savedServico = servicoService.save(servico);

        assertNotNull(savedServico);
        assertEquals("Servico Teste", savedServico.getNome());
    }

    @Test
    public void testDeleteServico() {
        doNothing().when(servicoRepositorio).deleteById(1L);

        assertDoesNotThrow(() -> servicoService.delete(1L));
        verify(servicoRepositorio, times(1)).deleteById(1L);
    }
}