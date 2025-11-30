package com.autobots.automanager.services;

import com.autobots.automanager.entidades.Credencial;
import com.autobots.automanager.exceptions.BusinessException;
import com.autobots.automanager.repositorios.CredencialRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CredencialService {

    @Autowired
    private CredencialRepositorio credencialRepositorio;

    public Credencial criarCredencial(Credencial credencial) {
        // Implementar lógica para criar uma nova credencial
        return credencialRepositorio.save(credencial);
    }

    public Optional<Credencial> buscarCredencialPorId(Long id) {
        // Implementar lógica para buscar uma credencial pelo ID
        return credencialRepositorio.findById(id);
    }

    public void deletarCredencial(Long id) {
        // Implementar lógica para deletar uma credencial
        if (!credencialRepositorio.existsById(id)) {
            throw new BusinessException("Credencial não encontrada");
        }
        credencialRepositorio.deleteById(id);
    }

    public Credencial atualizarCredencial(Long id, Credencial credencialAtualizada) {
        // Implementar lógica para atualizar uma credencial
        if (!credencialRepositorio.existsById(id)) {
            throw new BusinessException("Credencial não encontrada");
        }
        credencialAtualizada.setId(id);
        return credencialRepositorio.save(credencialAtualizada);
    }
}