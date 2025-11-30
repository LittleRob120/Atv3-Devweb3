package com.autobots.automanager.mappers;

import com.autobots.automanager.dto.VendaDTO;
import com.autobots.automanager.entidades.Venda;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VendaMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "valorTotal", target = "valorTotal")
    @Mapping(source = "dataVenda", target = "dataVenda")
    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "veiculo.id", target = "veiculoId")
    VendaDTO toDto(Venda venda);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "valorTotal", target = "valorTotal")
    @Mapping(source = "dataVenda", target = "dataVenda")
    @Mapping(source = "usuarioId", target = "usuario.id")
    @Mapping(source = "veiculoId", target = "veiculo.id")
    Venda toEntity(VendaDTO vendaDTO);
}