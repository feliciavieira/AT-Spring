package com.guilda.registro_aventureiros.service;

import com.guilda.registro_aventureiros.model.PainelTaticoMissao;
import com.guilda.registro_aventureiros.repository.jpa.PainelTaticoRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MissaoService {

    private final PainelTaticoRepository repository;

    public MissaoService(PainelTaticoRepository repository) {
        this.repository = repository;
    }

    @Cacheable("missoes_top")
    public List<PainelTaticoMissao> buscarTopMissões() {
        // Regra de negócio: Últimos 15 dias
        LocalDateTime limiteData = LocalDateTime.now().minusDays(15);

        return repository.findAll().stream()
                .filter(m -> m.getUltima_atualizacao() != null && m.getUltima_atualizacao().isAfter(limiteData))
                // Ordenar decrescente por índice de prontidão
                .sorted((m1, m2) -> m2.getIndice_prontidao().compareTo(m1.getIndice_prontidao()))
                // Somente os 10 primeiros
                .limit(10)
                .collect(Collectors.toList());
    }
}