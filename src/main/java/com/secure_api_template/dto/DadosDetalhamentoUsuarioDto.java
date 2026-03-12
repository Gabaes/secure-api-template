package com.secure_api_template.dto;

import com.secure_api_template.model.DadosRegistroConta;

public record DadosDetalhamentoUsuarioDto (Long id, String email) {

    public DadosDetalhamentoUsuarioDto(DadosRegistroConta usuario) {
        this(usuario.getId(), usuario.getEmail());
    }
}
