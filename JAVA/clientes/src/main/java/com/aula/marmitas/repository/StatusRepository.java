package com.aula.marmitas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.aula.marmitas.entity.clientes.Status;

public interface StatusRepository extends JpaRepository<Status, Long> { }
