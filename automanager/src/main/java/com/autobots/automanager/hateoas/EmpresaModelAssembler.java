import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

import com.autobots.automanager.dto.EmpresaDTO;
import com.autobots.automanager.entidades.Empresa;
import com.autobots.automanager.controles.EmpresaControle;

@Component
public class EmpresaModelAssembler extends RepresentationModelAssemblerSupport<Empresa, EntityModel<EmpresaDTO>> {

    public EmpresaModelAssembler() {
        super(EmpresaControle.class, EntityModel.class);
    }

    @Override
    public EntityModel<EmpresaDTO> toModel(Empresa empresa) {
        EmpresaDTO empresaDTO = new EmpresaDTO(empresa);
        return EntityModel.of(empresaDTO,
                linkTo(methodOn(EmpresaControle.class).getEmpresa(empresa.getId())).withSelfRel(),
                linkTo(methodOn(EmpresaControle.class).getAllEmpresas()).withRel("empresas"));
    }
}