package com.guilda.registro_aventureiros.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Immutable;
import java.time.LocalDateTime;

@Entity
@Immutable
@Data
@Table(name = "mv_painel_tatico_missao", schema = "operacoes")
public class PainelTaticoMissao {
    @Id
    private Long missao_id;
    private String titulo;
    private String status;
    private Double indice_prontidao;
    private LocalDateTime ultima_atualizacao;
}