package com.guilda.registro_aventureiros.dto;

import lombok.Data;

@Data
public class ProdutoDTO {
    private String nome;
    private String descricao;
    private String categoria;
    private Double preco;
}