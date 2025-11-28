package com.desafio_tecnico.nubank.dto;

import com.desafio_tecnico.nubank.model.Contato;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteResponseDto {

    private String nome;

    private List<Contato> contatos;


}
