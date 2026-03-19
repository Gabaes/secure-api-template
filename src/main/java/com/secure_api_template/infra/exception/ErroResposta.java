package com.secure_api_template.infra.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ErroResposta(
        LocalDateTime timestamp,
        Integer status,
        String erro,
        String mensagem,
        List<DadosValidacaoDto> detalhes
) {
}
