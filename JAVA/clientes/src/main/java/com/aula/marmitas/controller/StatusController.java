package com.aula.marmitas.controller;

import com.aula.marmitas.entity.clientes.Status;
import com.aula.marmitas.repository.StatusRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@RestController
@RequestMapping("/status")
public class StatusController {

    private final StatusRepository repo;

    public StatusController(StatusRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Status> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Status> buscar(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping @Transactional
    public Status criar(@RequestBody Status s) { return repo.save(s); }

    @PutMapping("/{id}") @Transactional
    public ResponseEntity<Status> atualizar(@PathVariable Long id, @RequestBody Status s) {
        return repo.findById(id).map(db -> {
            db.setAtivo(s.getAtivo());
            db.setInativo(s.getInativo());
            db.setBloqueado(s.getBloqueado());
            return ResponseEntity.ok(repo.save(db));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}") @Transactional
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
