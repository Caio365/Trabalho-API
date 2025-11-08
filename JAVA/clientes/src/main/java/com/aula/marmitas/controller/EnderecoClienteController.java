package com.aula.marmitas.controller;

// package com.aula.marmitas.controller;

import com.aula.marmitas.entity.clientes.EnderecoCliente;
import com.aula.marmitas.repository.EnderecoClienteRepository;
import com.aula.marmitas.repository.ClienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RestController
@RequestMapping("/enderecos")
public class EnderecoClienteController {

    private final EnderecoClienteRepository repo;
    private final ClienteRepository clienteRepo;

    public EnderecoClienteController(EnderecoClienteRepository repo, ClienteRepository clienteRepo) {
        this.repo = repo;
        this.clienteRepo = clienteRepo;
    }

    @GetMapping
    public List<EnderecoCliente> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<EnderecoCliente> buscar(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-cliente/{clienteId}")
    public List<EnderecoCliente> listarPorCliente(@PathVariable Long clienteId) {
        return repo.findByClienteId(clienteId);
    }

    @PostMapping @Transactional
    public ResponseEntity<EnderecoCliente> criar(@RequestParam Long clienteId, @RequestBody EnderecoCliente e) {
        return clienteRepo.findById(clienteId).map(cli -> {
            e.setCliente(cli);
            return ResponseEntity.ok(repo.save(e));
        }).orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/{id}") @Transactional
    public ResponseEntity<EnderecoCliente> atualizar(@PathVariable Long id, @RequestBody EnderecoCliente e) {
        return repo.findById(id).map(db -> {
            db.setLogradouro(e.getLogradouro());
            db.setNumero(e.getNumero());
            db.setComplemento(e.getComplemento());
            db.setBairro(e.getBairro());
            db.setCidade(e.getCidade());
            db.setUf(e.getUf());
            db.setCep(e.getCep());
            db.setPadrao(e.getPadrao());
            db.setLat(e.getLat());
            db.setLng(e.getLng());
            db.setCriadoEm(e.getCriadoEm());
            db.setAtualizadoEm(e.getAtualizadoEm());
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
