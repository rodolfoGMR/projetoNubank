package com.desafio_tecnico.nubank.controller;

import com.desafio_tecnico.nubank.dto.ContatoDto;
import com.desafio_tecnico.nubank.dto.ContatoResponseDTO;
import com.desafio_tecnico.nubank.service.ContatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contatos")
public class ContatoController {

    @Autowired
    ContatoService service;

    @PostMapping
    private ResponseEntity<ContatoResponseDTO> criarContato(@RequestBody ContatoDto contato) {
        ContatoResponseDTO dto = service.salvarContato(contato);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }



}
