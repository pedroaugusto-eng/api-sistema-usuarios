package com.meuprojeto.sistemadeusuarios.dto;

import lombok.Data;

import java.util.List;

@Data
public class ErroValidacaoDTO {
    private Integer status;
    List<String> mensagens;
}
