package com.autobots.automanager.services;

import com.autobots.automanager.dto.VendaDTO;
import com.autobots.automanager.entidades.Venda;
import com.autobots.automanager.exceptions.ResourceNotFoundException;
import com.autobots.automanager.repositorios.VendaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VendaService {

    @Autowired
    private VendaRepositorio vendaRepositorio;

    public List<Venda> findAll() {
        return vendaRepositorio.findAll();
    }

    public Venda findById(Long id) {
        Optional<Venda> venda = vendaRepositorio.findById(id);
        return venda.orElseThrow(() -> new ResourceNotFoundException("Venda not found with id " + id));
    }

    public Venda save(VendaDTO vendaDTO) {
        Venda venda = new Venda();
        // Map fields from vendaDTO to venda
        // Example: venda.setField(vendaDTO.getField());
        return vendaRepositorio.save(venda);
    }

    public Venda update(Long id, VendaDTO vendaDTO) {
        Venda venda = findById(id);
        // Update fields from vendaDTO to venda
        // Example: venda.setField(vendaDTO.getField());
        return vendaRepositorio.save(venda);
    }

    public void delete(Long id) {
        Venda venda = findById(id);
        vendaRepositorio.delete(venda);
    }
}