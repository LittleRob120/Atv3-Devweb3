import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.autobots.automanager.entidades.Veiculo;
import com.autobots.automanager.repositorios.VeiculoRepositorio;
import com.autobots.automanager.services.VeiculoService;

import java.util.Optional;

public class VeiculoServiceTests {

    @InjectMocks
    private VeiculoService veiculoService;

    @Mock
    private VeiculoRepositorio veiculoRepositorio;

    private Veiculo veiculo;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        veiculo = new Veiculo();
        veiculo.setId(1L);
        veiculo.setModelo("Fusca");
        veiculo.setMarca("Volkswagen");
    }

    @Test
    public void testFindById() {
        when(veiculoRepositorio.findById(1L)).thenReturn(Optional.of(veiculo));

        Veiculo foundVeiculo = veiculoService.findById(1L);

        assertNotNull(foundVeiculo);
        assertEquals("Fusca", foundVeiculo.getModelo());
        verify(veiculoRepositorio, times(1)).findById(1L);
    }

    @Test
    public void testSaveVeiculo() {
        when(veiculoRepositorio.save(veiculo)).thenReturn(veiculo);

        Veiculo savedVeiculo = veiculoService.save(veiculo);

        assertNotNull(savedVeiculo);
        assertEquals("Fusca", savedVeiculo.getModelo());
        verify(veiculoRepositorio, times(1)).save(veiculo);
    }

    @Test
    public void testDeleteVeiculo() {
        doNothing().when(veiculoRepositorio).deleteById(1L);

        veiculoService.delete(1L);

        verify(veiculoRepositorio, times(1)).deleteById(1L);
    }
}