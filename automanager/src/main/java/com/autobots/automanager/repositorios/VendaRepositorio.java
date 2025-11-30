package com.autobots.automanager.repositorios;

import com.autobots.automanager.entidades.Venda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendaRepositorio extends JpaRepository<Venda, Long> {
    // Custom query methods can be defined here if needed
}