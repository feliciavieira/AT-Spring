package com.guilda.registro_aventureiros.controller;

import com.guilda.registro_aventureiros.model.PainelTaticoMissao;
import com.guilda.registro_aventureiros.service.MissaoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/missoes")
public class MissaoController {

    private final MissaoService service;

    public MissaoController(MissaoService service) {
        this.service = service;
    }

    @GetMapping("/top15dias")
    public List<PainelTaticoMissao> getTopMissões() {
        return service.buscarTopMissões();
    }
}