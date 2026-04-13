package com.guilda.registro_aventureiros.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
@Table(name = "missao", schema = "aventura")
public class Missao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String nivelPerigo; // Fixo: Baixo, Médio, Alto, Crítico
    private String status; // Planejada, Em andamento, etc.

    @ManyToOne
    @JoinColumn(name = "organizacao_id")
    private Organizacao organizacao;

    @OneToMany(mappedBy = "missao")
    private List<ParticipacaoMissao> participantes;
}