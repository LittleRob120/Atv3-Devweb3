import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.autobots.automanager.entidades.Venda;
import com.autobots.automanager.repositorios.VendaRepositorio;
import com.autobots.automanager.services.VendaService;

import java.util.Optional;

public class VendaServiceTests {

    @InjectMocks
    private VendaService vendaService;

    @Mock
    private VendaRepositorio vendaRepositorio;

    private Venda venda;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        venda = new Venda();
        venda.setId(1L);
        // Set other properties of venda as needed
    }

    @Test
    public void testFindById() {
        when(vendaRepositorio.findById(1L)).thenReturn(Optional.of(venda));

        Venda foundVenda = vendaService.findById(1L);

        assertNotNull(foundVenda);
        assertEquals(venda.getId(), foundVenda.getId());
        verify(vendaRepositorio, times(1)).findById(1L);
    }

    @Test
    public void testSaveVenda() {
        when(vendaRepositorio.save(venda)).thenReturn(venda);

        Venda savedVenda = vendaService.save(venda);

        assertNotNull(savedVenda);
        assertEquals(venda.getId(), savedVenda.getId());
        verify(vendaRepositorio, times(1)).save(venda);
    }

    @Test
    public void testDeleteVenda() {
        doNothing().when(vendaRepositorio).deleteById(1L);

        vendaService.delete(1L);

        verify(vendaRepositorio, times(1)).deleteById(1L);
    }

    // Add more tests as needed
}