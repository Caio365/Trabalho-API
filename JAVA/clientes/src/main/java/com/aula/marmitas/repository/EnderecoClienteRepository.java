package com.aula.marmitas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import com.aula.marmitas.entity.clientes.EnderecoCliente;

public interface EnderecoClienteRepository extends JpaRepository<EnderecoCliente, Long> {
    List<EnderecoCliente> findByClienteId(Long clienteId);
    Optional<EnderecoCliente> findFirstByClienteIdAndPadraoTrue(Long clienteId);
}