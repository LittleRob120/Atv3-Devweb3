import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;
import com.autobots.automanager.dto.MercadoriaDTO;
import com.autobots.automanager.entidades.Mercadoria;
import org.springframework.hateoas.EntityModel;

@Component
public class MercadoriaModelAssembler extends RepresentationModelAssemblerSupport<Mercadoria, MercadoriaDTO> {

    public MercadoriaModelAssembler() {
        super(MercadoriaControle.class, MercadoriaDTO.class);
    }

    @Override
    public MercadoriaDTO toModel(Mercadoria mercadoria) {
        MercadoriaDTO mercadoriaDTO = new MercadoriaDTO();
        // Map fields from Mercadoria to MercadoriaDTO
        mercadoriaDTO.setId(mercadoria.getId());
        mercadoriaDTO.setNome(mercadoria.getNome());
        mercadoriaDTO.setDescricao(mercadoria.getDescricao());
        mercadoriaDTO.setPreco(mercadoria.getPreco());
        // Add HATEOAS links if necessary
        return mercadoriaDTO;
    }
}