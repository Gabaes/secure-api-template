package com.secure_api_template.controller;

import com.secure_api_template.dto.DadosAtualizacaoDoUsuarioDto;
import com.secure_api_template.dto.DadosDetalhamentoUsuarioDto;
import com.secure_api_template.dto.DadosRegistroContaDto;
import com.secure_api_template.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping()
    public ResponseEntity <List<DadosDetalhamentoUsuarioDto>> buscarUsuarios() {
        List<DadosDetalhamentoUsuarioDto> usuariosAtivos = usuarioService.buscarUsuariosAtivos();

        return ResponseEntity.ok(usuariosAtivos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoUsuarioDto> buscarUsuarioPeloId(@PathVariable Long id) {
        DadosDetalhamentoUsuarioDto usuario = usuarioService.buscarUsuarioPeloId(id);

        return ResponseEntity.ok(usuario);
    }

    @PostMapping()
    public ResponseEntity<Void> registrarConta(@RequestBody @Valid DadosRegistroContaDto dadosRegistroContaDto) {
        usuarioService.registrarNovoUsuario(dadosRegistroContaDto);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoUsuarioDto> atualizarDadosUsuario(@PathVariable Long id, @Valid @RequestBody DadosAtualizacaoDoUsuarioDto dadosAtualizacaoDoUsuarioDto) {
        DadosDetalhamentoUsuarioDto usuarioAtualizado = usuarioService.atualizarDadosUsuario(id, dadosAtualizacaoDoUsuarioDto);

        return ResponseEntity.ok(usuarioAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuarioPorId(@PathVariable Long id) {
        usuarioService.deletarUsuarioPorId(id);

        return ResponseEntity.noContent().build();
    }

}
