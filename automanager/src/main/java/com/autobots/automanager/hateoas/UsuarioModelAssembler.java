package com.autobots.automanager.hateoas;

import com.autobots.automanager.dto.UsuarioDTO;
import com.autobots.automanager.entidades.Usuario;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;

@Component
public class UsuarioModelAssembler extends RepresentationModelAssemblerSupport<Usuario, EntityModel<UsuarioDTO>> {

    public UsuarioModelAssembler() {
        super(Usuario.class, EntityModel.class);
    }

    @Override
    public EntityModel<UsuarioDTO> toModel(Usuario usuario) {
        UsuarioDTO usuarioDTO = new UsuarioDTO(usuario);
        return EntityModel.of(usuarioDTO,
                linkTo(UsuarioControle.class).slash(usuario.getId()).withSelfRel(),
                linkTo(UsuarioControle.class).withRel("usuarios"));
    }
}