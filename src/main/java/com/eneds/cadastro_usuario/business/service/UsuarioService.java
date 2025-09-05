package com.eneds.cadastro_usuario.business.service;

import com.eneds.cadastro_usuario.business.serviceImpl.UsuarioServiceImpl;
import com.eneds.cadastro_usuario.infraestructure.entitys.Usuario;
import org.springframework.stereotype.Service;

@Service
public interface UsuarioService {

    void salvarUsuario(Usuario usuario);

    void deletarUsuarioPorEmail(String email);

    Usuario buscarUsuarioPorEmail(String email);

    Usuario autalizarusuarioPorId(Long id, Usuario usuario);


}
