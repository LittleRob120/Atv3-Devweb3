package com.autobots.automanager.services;

import com.autobots.automanager.dto.MercadoriaDTO;
import com.autobots.automanager.entidades.Mercadoria;
import com.autobots.automanager.exceptions.ResourceNotFoundException;
import com.autobots.automanager.mappers.MercadoriaMapper;
import com.autobots.automanager.repositorios.MercadoriaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MercadoriaService {

    @Autowired
    private MercadoriaRepositorio mercadoriaRepositorio;

    @Autowired
    private MercadoriaMapper mercadoriaMapper;

    public List<MercadoriaDTO> findAll() {
        List<Mercadoria> mercadorias = mercadoriaRepositorio.findAll();
        return mercadoriaMapper.toDtoList(mercadorias);
    }

    public MercadoriaDTO findById(Long id) {
        Optional<Mercadoria> mercadoria = mercadoriaRepositorio.findById(id);
        return mercadoria.map(mercadoriaMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Mercadoria not found with id " + id));
    }

    public MercadoriaDTO save(MercadoriaDTO mercadoriaDTO) {
        Mercadoria mercadoria = mercadoriaMapper.toEntity(mercadoriaDTO);
        Mercadoria savedMercadoria = mercadoriaRepositorio.save(mercadoria);
        return mercadoriaMapper.toDto(savedMercadoria);
    }

    public void delete(Long id) {
        if (!mercadoriaRepositorio.existsById(id)) {
            throw new ResourceNotFoundException("Mercadoria not found with id " + id);
        }
        mercadoriaRepositorio.deleteById(id);
    }
}