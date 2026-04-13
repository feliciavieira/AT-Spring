package com.guilda.registro_aventureiros.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "companheiro", schema = "aventura")
public class Companheiro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String especie;
    private int indiceLealdade;

    @OneToOne
    @JoinColumn(name = "aventureiro_id")
    private Aventureiro aventureiro; // O companheiro pertence a um aventureiro
}