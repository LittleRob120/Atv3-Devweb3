import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;
import com.autobots.automanager.controles.CredencialControle;
import com.autobots.automanager.dto.CredencialDTO;
import com.autobots.automanager.entidades.Credencial;
import org.springframework.hateoas.EntityModel;

@Component
public class CredencialModelAssembler extends RepresentationModelAssemblerSupport<Credencial, EntityModel<CredencialDTO>> {

    public CredencialModelAssembler() {
        super(CredencialControle.class, EntityModel.class);
    }

    @Override
    public EntityModel<CredencialDTO> toModel(Credencial credencial) {
        CredencialDTO credencialDTO = new CredencialDTO(credencial);
        return EntityModel.of(credencialDTO,
                linkTo(methodOn(CredencialControle.class).getCredencial(credencial.getId())).withSelfRel(),
                linkTo(methodOn(CredencialControle.class).getAllCredenciais()).withRel("credenciais"));
    }
}