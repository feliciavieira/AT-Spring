package com.guilda.registro_aventureiros.repository.jpa;

import com.guilda.registro_aventureiros.model.PainelTaticoMissao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PainelTaticoRepository extends JpaRepository<PainelTaticoMissao, Long> {
}