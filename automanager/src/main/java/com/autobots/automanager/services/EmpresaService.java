package com.autobots.automanager.services;

import com.autobots.automanager.dto.EmpresaDTO;
import com.autobots.automanager.entidades.Empresa;
import com.autobots.automanager.exceptions.ResourceNotFoundException;
import com.autobots.automanager.mappers.EmpresaMapper;
import com.autobots.automanager.repositorios.EmpresaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpresaService {

    @Autowired
    private EmpresaRepositorio empresaRepositorio;

    @Autowired
    private EmpresaMapper empresaMapper;

    public List<EmpresaDTO> findAll() {
        List<Empresa> empresas = empresaRepositorio.findAll();
        return empresaMapper.toDtoList(empresas);
    }

    public EmpresaDTO findById(Long id) {
        Optional<Empresa> empresa = empresaRepositorio.findById(id);
        return empresa.map(empresaMapper::toDto)
                      .orElseThrow(() -> new ResourceNotFoundException("Empresa not found with id " + id));
    }

    public EmpresaDTO save(EmpresaDTO empresaDTO) {
        Empresa empresa = empresaMapper.toEntity(empresaDTO);
        empresa = empresaRepositorio.save(empresa);
        return empresaMapper.toDto(empresa);
    }

    public void delete(Long id) {
        if (!empresaRepositorio.existsById(id)) {
            throw new ResourceNotFoundException("Empresa not found with id " + id);
        }
        empresaRepositorio.deleteById(id);
    }
}