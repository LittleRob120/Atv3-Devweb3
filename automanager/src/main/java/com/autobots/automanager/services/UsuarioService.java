package com.autobots.automanager.services;

import com.autobots.automanager.dto.UsuarioDTO;
import com.autobots.automanager.entidades.Usuario;
import com.autobots.automanager.exceptions.ResourceNotFoundException;
import com.autobots.automanager.repositorios.UsuarioRepositorio;
import com.autobots.automanager.mappers.UsuarioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private UsuarioMapper usuarioMapper;

    public List<UsuarioDTO> findAll() {
        List<Usuario> usuarios = usuarioRepositorio.findAll();
        return usuarioMapper.toDtoList(usuarios);
    }

    public UsuarioDTO findById(Long id) {
        Usuario usuario = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com id: " + id));
        return usuarioMapper.toDto(usuario);
    }

    public UsuarioDTO save(UsuarioDTO usuarioDTO) {
        Usuario usuario = usuarioMapper.toEntity(usuarioDTO);
        usuario = usuarioRepositorio.save(usuario);
        return usuarioMapper.toDto(usuario);
    }

    public void delete(Long id) {
        if (!usuarioRepositorio.existsById(id)) {
            throw new ResourceNotFoundException("Usuário não encontrado com id: " + id);
        }
        usuarioRepositorio.deleteById(id);
    }
}