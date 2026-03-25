package com.meuprojeto.sistemadeusuarios.exception;

import com.meuprojeto.sistemadeusuarios.dto.ErroValidacaoDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class TratadorDeErros {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroValidacaoDTO> tratarErrosDeValidacao(MethodArgumentNotValidException ex) {

        List<String> erros = new ArrayList<>();

        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            String mensagemLimpa = fieldError.getField() + ": " + fieldError.getDefaultMessage();
            erros.add(mensagemLimpa);
        }

        ErroValidacaoDTO erro = new ErroValidacaoDTO();
        erro.setStatus(400);
        erro.setMensagens(erros);
        return ResponseEntity.badRequest().body(erro);
    }
}