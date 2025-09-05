package com.eneds.cadastro_usuario.business.serviceImpl;

import com.eneds.cadastro_usuario.business.service.UsuarioService;
import com.eneds.cadastro_usuario.infraestructure.entitys.Usuario;
import com.eneds.cadastro_usuario.infraestructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.events.Event;

import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;


    public UsuarioServiceImpl(UsuarioRepository repository) {
        this.repository = repository;

    }

    @Override
    public void salvarUsuario(Usuario usuario){
        repository.saveAndFlush(usuario);

    }

    @Override
    public Usuario buscarUsuarioPorEmail(String email){

        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );

    }

    @Override
    public void deletarUsuarioPorEmail(String email){
        repository.deleteByEmail(email);
    }

    @Override
    public Usuario autalizarusuarioPorId(Long id, Usuario usuario){
        Usuario usuarioEntity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Usuário não encontrado"));
        Usuario usuarioAtualizado = Usuario.builder()
                .email(usuario.getEmail() != null ?
                        usuario.getEmail() : usuarioEntity.getEmail())
                .nome(usuario.getNome() != null?
                        usuario.getNome() : usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .build();

        return repository.saveAndFlush(usuarioAtualizado);

    }



}
