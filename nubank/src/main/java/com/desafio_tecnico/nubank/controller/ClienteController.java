package com.desafio_tecnico.nubank.controller;

import com.desafio_tecnico.nubank.dto.ClienteDto;
import com.desafio_tecnico.nubank.dto.ClienteResponseDto;
import com.desafio_tecnico.nubank.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/clientes")
@RestController
public class ClienteController {

    @Autowired
    ClienteService service;

    @PostMapping
    private ResponseEntity<ClienteResponseDto> salvarCliente(@RequestBody ClienteDto clienteDto) {
        ClienteResponseDto dto = service.
        return ResponseEntity()
    }

}
