package com.guilda.registro_aventureiros.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "usuario", schema = "audit")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;

    @ManyToOne
    @JoinColumn(name = "organizacao_id")
    private Organizacao organizacao; // Um usuário pertence a uma organização
}