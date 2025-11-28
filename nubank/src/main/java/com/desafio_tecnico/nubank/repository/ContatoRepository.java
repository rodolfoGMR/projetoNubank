package com.desafio_tecnico.nubank.repository;

import com.desafio_tecnico.nubank.model.Contato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoRepository extends JpaRepository<Contato, Integer> {
}
