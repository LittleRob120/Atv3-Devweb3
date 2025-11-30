package com.autobots.automanager.mappers;

import com.autobots.automanager.dto.MercadoriaDTO;
import com.autobots.automanager.entidades.Mercadoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MercadoriaMapper {

    @Mapping(target = "id", source = "mercadoria.id")
    @Mapping(target = "nome", source = "mercadoria.nome")
    @Mapping(target = "preco", source = "mercadoria.preco")
    @Mapping(target = "descricao", source = "mercadoria.descricao")
    MercadoriaDTO toDto(Mercadoria mercadoria);

    @Mapping(target = "id", source = "mercadoriaDTO.id")
    @Mapping(target = "nome", source = "mercadoriaDTO.nome")
    @Mapping(target = "preco", source = "mercadoriaDTO.preco")
    @Mapping(target = "descricao", source = "mercadoriaDTO.descricao")
    Mercadoria toEntity(MercadoriaDTO mercadoriaDTO);
}