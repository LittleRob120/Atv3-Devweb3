package com.autobots.automanager.services;

import com.autobots.automanager.dto.VeiculoDTO;
import com.autobots.automanager.entidades.Veiculo;
import com.autobots.automanager.exceptions.ResourceNotFoundException;
import com.autobots.automanager.repositorios.VeiculoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeiculoService {

    @Autowired
    private VeiculoRepositorio veiculoRepositorio;

    public List<VeiculoDTO> findAll() {
        return veiculoRepositorio.findAll().stream()
                .map(this::convertToDTO)
                .toList();
    }

    public VeiculoDTO findById(Long id) {
        Veiculo veiculo = veiculoRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Veículo não encontrado com id: " + id));
        return convertToDTO(veiculo);
    }

    public VeiculoDTO save(VeiculoDTO veiculoDTO) {
        Veiculo veiculo = convertToEntity(veiculoDTO);
        veiculo = veiculoRepositorio.save(veiculo);
        return convertToDTO(veiculo);
    }

    public void delete(Long id) {
        if (!veiculoRepositorio.existsById(id)) {
            throw new ResourceNotFoundException("Veículo não encontrado com id: " + id);
        }
        veiculoRepositorio.deleteById(id);
    }

    private VeiculoDTO convertToDTO(Veiculo veiculo) {
        // Implementar a conversão de Veiculo para VeiculoDTO
        return new VeiculoDTO(); // Placeholder
    }

    private Veiculo convertToEntity(VeiculoDTO veiculoDTO) {
        // Implementar a conversão de VeiculoDTO para Veiculo
        return new Veiculo(); // Placeholder
    }
}