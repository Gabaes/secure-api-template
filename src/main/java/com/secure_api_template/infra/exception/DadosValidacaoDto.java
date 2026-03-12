package com.secure_api_template.infra.exception;

import org.springframework.validation.FieldError;

public record DadosValidacaoDto(String campo, String mensagem) {

    public DadosValidacaoDto(FieldError fieldError) {
        this(fieldError.getField(), fieldError.getDefaultMessage());
    }
}
