package com.secure_api_template.model;

import com.secure_api_template.dto.DadosAtualizacaoDoUsuarioDto;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Collection;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class DadosRegistroConta implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    private String email;
    private String senha;
    private Boolean ativo = true;

    public DadosRegistroConta (String email, String senha) {
        this.email = email;
        this.senha = senha;
    }

    public void atualizarInformaçoes(DadosAtualizacaoDoUsuarioDto dadosAtualizacaoDoUsuarioDto, PasswordEncoder passwordEncoder) {
        if (dadosAtualizacaoDoUsuarioDto.email() != null && !dadosAtualizacaoDoUsuarioDto.email().isBlank()) {
            this.email = dadosAtualizacaoDoUsuarioDto.email();
        }

        if (dadosAtualizacaoDoUsuarioDto.senha() != null && !dadosAtualizacaoDoUsuarioDto.senha().isBlank()) {
            this.senha = passwordEncoder.encode(dadosAtualizacaoDoUsuarioDto.senha());
        }
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public @Nullable String getPassword() {
        return senha;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return this.ativo;
    }
}
