package com.autobots.automanager.mappers;

import com.autobots.automanager.dto.ServicoDTO;
import com.autobots.automanager.entidades.Servico;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ServicoMapper {

    @Mapping(target = "id", source = "servico.id")
    @Mapping(target = "nome", source = "servico.nome")
    @Mapping(target = "descricao", source = "servico.descricao")
    ServicoDTO toDto(Servico servico);

    @Mapping(target = "id", source = "servicoDTO.id")
    @Mapping(target = "nome", source = "servicoDTO.nome")
    @Mapping(target = "descricao", source = "servicoDTO.descricao")
    Servico toEntity(ServicoDTO servicoDTO);
}