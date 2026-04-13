package com.guilda.registro_aventureiros.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "participacao_missao", schema = "aventura")
public class ParticipacaoMissao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "missao_id")
    private Missao missao;

    @ManyToOne
    @JoinColumn(name = "aventureiro_id")
    private Aventureiro aventureiro;

    private String papelNaMissao;
    private Double recompensaOuro;
    private boolean destaqueMvp;
    private LocalDateTime dataRegistro = LocalDateTime.now();
}