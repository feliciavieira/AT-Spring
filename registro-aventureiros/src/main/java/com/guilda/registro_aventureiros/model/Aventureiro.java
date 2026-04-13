package com.guilda.registro_aventureiros.model;

import com.guilda.registro_aventureiros.model.enums.Classe;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "aventureiro", schema = "aventura")
public class Aventureiro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    @Column(nullable = false, length = 120)
    private String nome;

    @Enumerated(EnumType.STRING)
    private Classe classe;

    @Min(value = 1, message = "O nivel deve ser no mínimo 1")
    private int nivel;

    private boolean ativo = true;

    @ManyToOne
    @JoinColumn(name = "organizacao_id")
    private Organizacao organizacao;

    @ManyToOne
    @JoinColumn(name = "usuario_cadastro_id")
    private Usuario usuarioResponsavel;

    private LocalDateTime dataCriacao = LocalDateTime.now();
}