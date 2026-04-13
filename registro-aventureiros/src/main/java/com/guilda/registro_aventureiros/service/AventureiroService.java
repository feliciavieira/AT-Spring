package com.guilda.registro_aventureiros.service;

import com.guilda.registro_aventureiros.model.Aventureiro;
import com.guilda.registro_aventureiros.document.RegistroLog;
import com.guilda.registro_aventureiros.model.enums.Classe;
import com.guilda.registro_aventureiros.repository.jpa.AventureiroRepository;
import com.guilda.registro_aventureiros.repository.mongo.LogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AventureiroService {

    private final AventureiroRepository aventureiroRepository;
    private final LogRepository logRepository;

    public Aventureiro salvar(Aventureiro aventureiro) {
        Aventureiro salvo = aventureiroRepository.save(aventureiro);

        RegistroLog log = new RegistroLog();
        log.setMensagem("Novo aventureiro registrado: " + salvo.getNome());
        log.setDataHora(LocalDateTime.now());

        logRepository.save(log);

        return salvo;
    }

    public Page<Aventureiro> listarPaginado(int page, int size) {
        return aventureiroRepository.findAll(PageRequest.of(page, size));
    }

    @PostConstruct
    public void popularGuilda() {
        if (aventureiroRepository.count() == 0) {
            for (int i = 1; i <= 100; i++) {
                Aventureiro a = new Aventureiro();
                a.setNome("Aventureiro " + i);
                a.setClasse(Classe.GUERREIRO);
                a.setNivel(1);
                a.setAtivo(true);
                aventureiroRepository.save(a);
            }
        }
    }
}