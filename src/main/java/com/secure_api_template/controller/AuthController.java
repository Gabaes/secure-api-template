package com.secure_api_template.controller;

import com.secure_api_template.dto.DadosAutenticacaoDto;
import com.secure_api_template.dto.DadosTokenJwt;
import com.secure_api_template.infra.security.TokenService;
import com.secure_api_template.model.DadosRegistroConta;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AuthController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacaoDto dadosAutenticacaoDto) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(dadosAutenticacaoDto.email(), dadosAutenticacaoDto.senha());

        Authentication authentication = authenticationManager.authenticate(authenticationToken);

        DadosRegistroConta usuarioAutenticado = (DadosRegistroConta) authentication.getPrincipal();

        String tokenJWT = tokenService.gerarToken(usuarioAutenticado);

        return ResponseEntity.ok(new DadosTokenJwt(tokenJWT));
    }
}
