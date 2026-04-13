package com.guilda.registro_aventureiros.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "organizacao", schema = "audit")
public class Organizacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
}