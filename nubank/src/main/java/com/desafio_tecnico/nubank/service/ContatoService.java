package com.desafio_tecnico.nubank.service;

import com.desafio_tecnico.nubank.dto.ContatoDto;
import com.desafio_tecnico.nubank.dto.ContatoResponseDTO;
import com.desafio_tecnico.nubank.exception.BusinessException;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class ContatoService {

    private final static String ERRO_CONTATO_NAO_ENCONTRADO = "Não possui id cliente";

    public ContatoResponseDTO salvarContato(ContatoDto contatoDto) {

        if (Objects.isNull(contatoDto.getIdCliente()))
            throw new BusinessException(ERRO_CONTATO_NAO_ENCONTRADO);

        ContatoResponseDTO response = new ContatoResponseDTO();
        response.setEmail(contatoDto.getEmail());
        response.setTelefone(contatoDto.getTelefone());
        return response;
    }



}
