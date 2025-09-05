package com.eneds.cadastro_usuario.infraestructure.repository;


import com.eneds.cadastro_usuario.infraestructure.entitys.Usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository <Usuario, Long> {

    /**
     * Utilizar Optional evita o Null pointer exeption
     * toda vez que o uso, é necessário criar uma excessão
     * como uma alternativa caso o que está sendo pesquisado não exista
     */
    Optional<Usuario> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);




}
