package com.aula.marmitas.controller;

import com.aula.marmitas.entity.clientes.Cliente;
import com.aula.marmitas.repository.ClienteRepository;
import com.aula.marmitas.repository.StatusRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository repo;
    private final StatusRepository statusRepo;

    public ClienteController(ClienteRepository repo, StatusRepository statusRepo) {
        this.repo = repo;
        this.statusRepo = statusRepo;
    }

    @GetMapping
    public List<Cliente> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscar(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

 @PostMapping
@Transactional
public ResponseEntity<?> criar(@RequestBody Cliente c) {
    Long statusId = extractStatusId(c);
    if (statusId == null) {
        return ResponseEntity.badRequest().body("status.id é obrigatório");
    }

    return statusRepo.findById(statusId)
        .map(st -> {
            c.setStatus(st);               // anexa a entidade gerenciada
            Cliente salvo = repo.save(c);
            // se estiver usando DTO, mantenha:
            ClienteDTO out = ClienteDTO.from(salvo);
            return ResponseEntity.ok(out);
        })
        .orElseGet(() -> ResponseEntity.<ClienteDTO>badRequest().body(null));
}

// DTO super simples para resposta
record ClienteDTO(Long id, String nome, String telefone, String email,
                  java.time.LocalDate dataNascimento, String cpf, Long statusId) {
    static ClienteDTO from(Cliente c) {
        return new ClienteDTO(
            c.getId(), c.getNome(), c.getTelefone(), c.getEmail(),
            c.getDataNascimento(), c.getCpf(),
            (c.getStatus() != null ? c.getStatus().getId() : null)
        );
    }
}

    @PutMapping("/{id}") @Transactional
    public ResponseEntity<Cliente> atualizar(@PathVariable Long id, @RequestBody Cliente c) {
        return repo.findById(id).map(db -> {
            db.setNome(c.getNome());
            db.setTelefone(c.getTelefone());
            db.setEmail(c.getEmail());
            db.setCpf(c.getCpf());
            db.setDataNascimento(c.getDataNascimento());
            db.setCriadoEm(c.getCriadoEm());
            db.setAtualizadoEm(c.getAtualizadoEm());
            db.setStatus(c.getStatus());
            return ResponseEntity.ok(repo.save(db));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/status/{statusId}") @Transactional
    public ResponseEntity<Cliente> alterarStatus(@PathVariable Long id, @PathVariable Long statusId) {
        return repo.findById(id).flatMap(cli ->
            statusRepo.findById(statusId).map(st -> {
                cli.setStatus(st);
                return ResponseEntity.ok(repo.save(cli));
            })
        ).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}") @Transactional
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private Long extractStatusId(Cliente cliente) {
        return cliente.getStatus() != null ? cliente.getStatus().getId() : null;
    }
}
