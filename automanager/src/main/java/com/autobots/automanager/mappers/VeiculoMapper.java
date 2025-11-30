package com.autobots.automanager.mappers;

import com.autobots.automanager.dto.VeiculoDTO;
import com.autobots.automanager.entidades.Veiculo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VeiculoMapper {

    @Mapping(target = "id", source = "veiculo.id")
    @Mapping(target = "modelo", source = "veiculo.modelo")
    @Mapping(target = "marca", source = "veiculo.marca")
    @Mapping(target = "ano", source = "veiculo.ano")
    @Mapping(target = "placa", source = "veiculo.placa")
    VeiculoDTO toDto(Veiculo veiculo);

    @Mapping(target = "id", source = "veiculoDTO.id")
    @Mapping(target = "modelo", source = "veiculoDTO.modelo")
    @Mapping(target = "marca", source = "veiculoDTO.marca")
    @Mapping(target = "ano", source = "veiculoDTO.ano")
    @Mapping(target = "placa", source = "veiculoDTO.placa")
    Veiculo toEntity(VeiculoDTO veiculoDTO);
}