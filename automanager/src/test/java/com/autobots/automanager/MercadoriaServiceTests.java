import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest
public class MercadoriaServiceTests {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private MercadoriaService mercadoriaService;

    @InjectMocks
    private MercadoriaControle mercadoriaControle;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetMercadoriaById() throws Exception {
        Long id = 1L;
        MercadoriaDTO mercadoriaDTO = new MercadoriaDTO();
        mercadoriaDTO.setId(id);
        mercadoriaDTO.setNome("Produto Teste");

        when(mercadoriaService.findById(id)).thenReturn(mercadoriaDTO);

        mockMvc.perform(get("/mercadorias/{id}", id)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.nome").value("Produto Teste"));
    }

    @Test
    public void testCreateMercadoria() throws Exception {
        MercadoriaDTO mercadoriaDTO = new MercadoriaDTO();
        mercadoriaDTO.setNome("Novo Produto");

        when(mercadoriaService.save(any(MercadoriaDTO.class))).thenReturn(mercadoriaDTO);

        mockMvc.perform(post("/mercadorias")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\":\"Novo Produto\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Novo Produto"));
    }

    @Test
    public void testUpdateMercadoria() throws Exception {
        Long id = 1L;
        MercadoriaDTO mercadoriaDTO = new MercadoriaDTO();
        mercadoriaDTO.setId(id);
        mercadoriaDTO.setNome("Produto Atualizado");

        when(mercadoriaService.update(eq(id), any(MercadoriaDTO.class))).thenReturn(mercadoriaDTO);

        mockMvc.perform(put("/mercadorias/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\":\"Produto Atualizado\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Produto Atualizado"));
    }

    @Test
    public void testDeleteMercadoria() throws Exception {
        Long id = 1L;

        doNothing().when(mercadoriaService).delete(id);

        mockMvc.perform(delete("/mercadorias/{id}", id))
                .andExpect(status().isNoContent());
    }
}