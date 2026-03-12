package com.secure_api_template.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record DadosRegistroContaDto(

        @Email(message = "Email deve ser válido")
        @NotBlank(message = "Email não pode estar vazio")
        String email,

        @NotBlank(message = "Senha não pode estar vazio")
        String senha
) {}
