package com.eneds.cadastro_usuario.controller;

import com.eneds.cadastro_usuario.business.service.UsuarioService;
import com.eneds.cadastro_usuario.infraestructure.entitys.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    /**
     * Não é o mais adequado expor a Entity
     * O ideal é utilizar um DTO
     */
    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario){

        usuarioService.salvarUsuario(usuario);

        return ResponseEntity.ok().build();

    }

    @GetMapping
    public ResponseEntity<Usuario> buscarUsuarioPorEmail(@RequestParam String email){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email){
        usuarioService.deletarUsuarioPorEmail(email);
        return  ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarUsuarioPorId(@RequestParam Long id, @RequestBody Usuario usuario){
        usuarioService.autalizarusuarioPorId(id, usuario);
        return ResponseEntity.ok().build();

    }
}
