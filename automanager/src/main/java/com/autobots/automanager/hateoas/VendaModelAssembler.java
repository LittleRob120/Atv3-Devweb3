package com.autobots.automanager.hateoas;

import com.autobots.automanager.dto.VendaDTO;
import com.autobots.automanager.entidades.Venda;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class VendaModelAssembler extends RepresentationModelAssemblerSupport<Venda, EntityModel<VendaDTO>> {

    public VendaModelAssembler() {
        super(VendaControle.class, EntityModel.class);
    }

    @Override
    public EntityModel<VendaDTO> toModel(Venda venda) {
        VendaDTO vendaDTO = new VendaDTO(venda);
        return EntityModel.of(vendaDTO,
                linkTo(methodOn(VendaControle.class).getVenda(venda.getId())).withSelfRel(),
                linkTo(methodOn(VendaControle.class).getAllVendas()).withRel("vendas"));
    }
}