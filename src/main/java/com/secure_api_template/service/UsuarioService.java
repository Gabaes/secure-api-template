package com.secure_api_template.service;

import com.secure_api_template.dto.DadosAtualizacaoDoUsuarioDto;
import com.secure_api_template.dto.DadosDetalhamentoUsuarioDto;
import com.secure_api_template.dto.DadosRegistroContaDto;
import com.secure_api_template.infra.exception.EmailJaCadastradoException;
import com.secure_api_template.model.DadosRegistroConta;
import com.secure_api_template.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<DadosDetalhamentoUsuarioDto> buscarUsuariosAtivos() {
        List<DadosRegistroConta> usuarios = usuarioRepository.findAllByAtivoTrue();

        return usuarios.stream()
                .map(u -> new DadosDetalhamentoUsuarioDto(u))
                .toList();
    }

    public DadosDetalhamentoUsuarioDto buscarUsuarioPeloId(Long id) {
        return usuarioRepository.findById(id)
                .map(u -> new DadosDetalhamentoUsuarioDto(u))
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com o ID: " + id));
    }

    public void registrarNovoUsuario(DadosRegistroContaDto dadosRegistroContaDto) {
        if (usuarioRepository.findByEmail(dadosRegistroContaDto.email()).isPresent()) {
            throw new EmailJaCadastradoException("Email já cadastrado");
        }

        DadosRegistroConta usuario = new DadosRegistroConta(dadosRegistroContaDto.email(), passwordEncoder.encode(dadosRegistroContaDto.senha()));

        usuarioRepository.save(usuario);
    }

    public DadosDetalhamentoUsuarioDto atualizarDadosUsuario(Long id, DadosAtualizacaoDoUsuarioDto dadosAtualizacaoDoUsuarioDto) {
        DadosRegistroConta usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com o ID: " + id));

        usuario.atualizarInformacoes(dadosAtualizacaoDoUsuarioDto, passwordEncoder);

        usuarioRepository.save(usuario);

        return new DadosDetalhamentoUsuarioDto(usuario);
    }

    public void deletarUsuarioPorId(Long id) {
        DadosRegistroConta usuarioParaInativar = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com o ID: " + id));

        usuarioParaInativar.setAtivo(false);

        usuarioRepository.save(usuarioParaInativar);
    }
}
