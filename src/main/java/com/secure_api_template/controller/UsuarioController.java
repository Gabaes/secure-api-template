package com.secure_api_template.controller;

import com.secure_api_template.dto.DadosAtualizacaoDoUsuarioDto;
import com.secure_api_template.dto.DadosDetalhamentoUsuarioDto;
import com.secure_api_template.dto.DadosRegistroContaDto;
import com.secure_api_template.model.DadosRegistroConta;
import com.secure_api_template.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping()
    public List<DadosDetalhamentoUsuarioDto> buscarUsuarios() {
        List<DadosRegistroConta> usuarios = usuarioRepository.findAllByAtivoTrue();

        return usuarios.stream()
                .map(u -> new DadosDetalhamentoUsuarioDto(u))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoUsuarioDto> buscarUsuarioPeloId(@PathVariable Long id) {
        Optional<DadosRegistroConta> usuario = usuarioRepository.findById(id);

         return usuario
                 .map(u -> ResponseEntity.ok(new DadosDetalhamentoUsuarioDto(u)))
                 .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping()
    public ResponseEntity<Void> registrarConta(@RequestBody @Valid DadosRegistroContaDto dadosRegistroContaDto) {

        DadosRegistroConta usuario = new DadosRegistroConta(
                dadosRegistroContaDto.email(),
                passwordEncoder.encode(dadosRegistroContaDto.senha())
        );

        usuarioRepository.save(usuario);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoUsuarioDto> atualizarDadosUsuario(@PathVariable Long id, @Valid @RequestBody DadosAtualizacaoDoUsuarioDto dadosAtualizacaoDoUsuarioDto) {
        Optional<DadosRegistroConta> dadosAntigosDoUsario = usuarioRepository.findById(id);

        if (dadosAntigosDoUsario.isPresent()) {
            DadosRegistroConta novosDadosDoUsuario = dadosAntigosDoUsario.get();

            novosDadosDoUsuario.atualizarInformacoes(dadosAtualizacaoDoUsuarioDto, passwordEncoder);

            usuarioRepository.save(novosDadosDoUsuario);
            return ResponseEntity.ok(new DadosDetalhamentoUsuarioDto(novosDadosDoUsuario));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuarioPorId(@PathVariable Long id) {
        Optional<DadosRegistroConta> usuarioEncontrado = usuarioRepository.findById(id);

        if (usuarioEncontrado.isPresent()) {
            DadosRegistroConta usuarioParaInativar = usuarioEncontrado.get();
            usuarioParaInativar.setAtivo(false);
            usuarioRepository.save(usuarioParaInativar);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
