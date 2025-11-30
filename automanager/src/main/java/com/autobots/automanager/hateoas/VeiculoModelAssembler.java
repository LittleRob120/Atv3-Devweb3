import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;
import com.autobots.automanager.entidades.Veiculo;
import com.autobots.automanager.dto.VeiculoDTO;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class VeiculoModelAssembler extends RepresentationModelAssemblerSupport<Veiculo, VeiculoDTO> {

    public VeiculoModelAssembler() {
        super(VeiculoControle.class, VeiculoDTO.class);
    }

    @Override
    public VeiculoDTO toModel(Veiculo veiculo) {
        VeiculoDTO veiculoDTO = new VeiculoDTO();
        // Map fields from Veiculo to VeiculoDTO
        veiculoDTO.setId(veiculo.getId());
        veiculoDTO.setModelo(veiculo.getModelo());
        veiculoDTO.setMarca(veiculo.getMarca());
        veiculoDTO.setAno(veiculo.getAno());
        // Add HATEOAS links
        veiculoDTO.add(linkTo(methodOn(VeiculoControle.class).getVeiculo(veiculo.getId())).withSelfRel());
        return veiculoDTO;
    }
}