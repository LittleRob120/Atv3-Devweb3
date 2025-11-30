package com.autobots.automanager.services;

import com.autobots.automanager.dto.ServicoDTO;
import com.autobots.automanager.entidades.Servico;
import com.autobots.automanager.exceptions.ResourceNotFoundException;
import com.autobots.automanager.repositorios.ServicoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicoService {

    @Autowired
    private ServicoRepositorio servicoRepositorio;

    public List<ServicoDTO> findAll() {
        // Logic to retrieve all services
        return servicoRepositorio.findAll();
    }

    public ServicoDTO findById(Long id) {
        // Logic to retrieve a service by ID
        Optional<Servico> servico = servicoRepositorio.findById(id);
        return servico.map(this::convertToDTO)
                      .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
    }

    public ServicoDTO save(ServicoDTO servicoDTO) {
        // Logic to save a new service
        Servico servico = convertToEntity(servicoDTO);
        servico = servicoRepositorio.save(servico);
        return convertToDTO(servico);
    }

    public ServicoDTO update(Long id, ServicoDTO servicoDTO) {
        // Logic to update an existing service
        if (!servicoRepositorio.existsById(id)) {
            throw new ResourceNotFoundException("Service not found with id: " + id);
        }
        Servico servico = convertToEntity(servicoDTO);
        servico.setId(id);
        servico = servicoRepositorio.save(servico);
        return convertToDTO(servico);
    }

    public void delete(Long id) {
        // Logic to delete a service
        if (!servicoRepositorio.existsById(id)) {
            throw new ResourceNotFoundException("Service not found with id: " + id);
        }
        servicoRepositorio.deleteById(id);
    }

    private ServicoDTO convertToDTO(Servico servico) {
        // Conversion logic from Servico to ServicoDTO
        return new ServicoDTO(servico.getId(), servico.getName(), servico.getDescription());
    }

    private Servico convertToEntity(ServicoDTO servicoDTO) {
        // Conversion logic from ServicoDTO to Servico
        return new Servico(servicoDTO.getId(), servicoDTO.getName(), servicoDTO.getDescription());
    }
}