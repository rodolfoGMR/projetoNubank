package com.desafio_tecnico.nubank.repository;

import com.desafio_tecnico.nubank.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface clienteRepository extends JpaRepository<Cliente, Integer> {
}
