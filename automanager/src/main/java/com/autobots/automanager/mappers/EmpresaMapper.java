package com.autobots.automanager.mappers;

import com.autobots.automanager.dto.EmpresaDTO;
import com.autobots.automanager.entidades.Empresa;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmpresaMapper {

    @Mapping(target = "id", source = "empresa.id")
    @Mapping(target = "nome", source = "empresa.nome")
    @Mapping(target = "endereco", source = "empresa.endereco")
    @Mapping(target = "telefone", source = "empresa.telefone")
    EmpresaDTO toDto(Empresa empresa);

    @Mapping(target = "id", source = "empresaDTO.id")
    @Mapping(target = "nome", source = "empresaDTO.nome")
    @Mapping(target = "endereco", source = "empresaDTO.endereco")
    @Mapping(target = "telefone", source = "empresaDTO.telefone")
    Empresa toEntity(EmpresaDTO empresaDTO);
}