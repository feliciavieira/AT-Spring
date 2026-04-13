package com.guilda.registro_aventureiros.controller;

import com.guilda.registro_aventureiros.model.Aventureiro;
import com.guilda.registro_aventureiros.service.AventureiroService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/aventureiros")
public class AventureiroController {

    private final AventureiroService service;

    public AventureiroController(AventureiroService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Aventureiro>> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<Aventureiro> pagedResult = service.listarPaginado(page, size);

        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Total-Count", String.valueOf(pagedResult.getTotalElements()));
        headers.add("X-Page", String.valueOf(page));
        headers.add("X-Size", String.valueOf(size));
        headers.add("X-Total-Pages", String.valueOf(pagedResult.getTotalPages()));

        return new ResponseEntity<>(pagedResult.getContent(), headers, HttpStatus.OK);
    }

    @PostMapping
    public Aventureiro adicionar(@RequestBody Aventureiro aventureiro) {
        return service.salvar(aventureiro);
    }

    @GetMapping("/produtos/busca")
    public String buscaSimulada(@RequestParam String termo) {
        return "Busca por '" + termo + "' enviada ao Elasticsearch via porta 9200.";
    }
}