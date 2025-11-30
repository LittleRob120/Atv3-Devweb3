package com.autobots.automanager.controles;

import com.autobots.automanager.entidades.Credencial;
import com.autobots.automanager.services.CredencialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/credenciais")
public class CredencialControle {

    @Autowired
    private CredencialService credencialService;

    @GetMapping
    public List<Credencial> listarCredenciais() {
        return credencialService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Credencial> obterCredencial(@PathVariable Long id) {
        Credencial credencial = credencialService.obterPorId(id);
        return ResponseEntity.ok(credencial);
    }

    @PostMapping
    public ResponseEntity<Credencial> criarCredencial(@RequestBody Credencial credencial) {
        Credencial novaCredencial = credencialService.criar(credencial);
        return ResponseEntity.status(201).body(novaCredencial);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Credencial> atualizarCredencial(@PathVariable Long id, @RequestBody Credencial credencial) {
        Credencial credencialAtualizada = credencialService.atualizar(id, credencial);
        return ResponseEntity.ok(credencialAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCredencial(@PathVariable Long id) {
        credencialService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}