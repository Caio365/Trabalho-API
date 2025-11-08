package com.aula.marmitas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.aula.marmitas.entity.clientes.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> { }

