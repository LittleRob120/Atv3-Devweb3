package com.autobots.automanager.controles;

import com.autobots.automanager.dto.MercadoriaDTO;
import com.autobots.automanager.services.MercadoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mercadorias")
public class MercadoriaControle {

    @Autowired
    private MercadoriaService mercadoriaService;

    @GetMapping
    public ResponseEntity<List<MercadoriaDTO>> listar() {
        List<MercadoriaDTO> mercadorias = mercadoriaService.listar();
        return ResponseEntity.ok(mercadorias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MercadoriaDTO> buscarPorId(@PathVariable Long id) {
        MercadoriaDTO mercadoria = mercadoriaService.buscarPorId(id);
        return ResponseEntity.ok(mercadoria);
    }

    @PostMapping
    public ResponseEntity<MercadoriaDTO> criar(@RequestBody MercadoriaDTO mercadoriaDTO) {
        MercadoriaDTO novaMercadoria = mercadoriaService.criar(mercadoriaDTO);
        return ResponseEntity.status(201).body(novaMercadoria);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MercadoriaDTO> atualizar(@PathVariable Long id, @RequestBody MercadoriaDTO mercadoriaDTO) {
        MercadoriaDTO mercadoriaAtualizada = mercadoriaService.atualizar(id, mercadoriaDTO);
        return ResponseEntity.ok(mercadoriaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        mercadoriaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}