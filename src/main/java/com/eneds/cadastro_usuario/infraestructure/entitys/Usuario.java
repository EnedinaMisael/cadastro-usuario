package com.eneds.cadastro_usuario.infraestructure.entitys;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder
@Table(name = "tbl_usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "nome")
    private String nome;





}
