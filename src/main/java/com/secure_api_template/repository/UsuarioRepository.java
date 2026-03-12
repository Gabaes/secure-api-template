package com.secure_api_template.repository;

import com.secure_api_template.model.DadosRegistroConta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<DadosRegistroConta, Long> {
    List<DadosRegistroConta> findAllByAtivoTrue();

    Optional<DadosRegistroConta> findByEmail(String email);
}
