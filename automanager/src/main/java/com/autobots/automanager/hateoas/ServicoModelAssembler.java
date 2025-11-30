import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;
import com.autobots.automanager.dto.ServicoDTO;
import com.autobots.automanager.entidades.Servico;
import org.springframework.hateoas.EntityModel;

@Component
public class ServicoModelAssembler extends RepresentationModelAssemblerSupport<Servico, EntityModel<ServicoDTO>> {

    public ServicoModelAssembler() {
        super(ServicoControle.class, EntityModel.class);
    }

    @Override
    public EntityModel<ServicoDTO> toModel(Servico servico) {
        ServicoDTO servicoDTO = new ServicoDTO(servico);
        return EntityModel.of(servicoDTO,
                linkTo(methodOn(ServicoControle.class).getServico(servico.getId())).withSelfRel(),
                linkTo(methodOn(ServicoControle.class).getAllServicos()).withRel("servicos"));
    }
}