package com.example.academia.controller;

import com.example.academia.document.AvaliacaoFisica;
import com.example.academia.service.AvaliacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/avaliacoes")
public class AvaliacaoController {

    private final AvaliacaoService service;

    public AvaliacaoController(AvaliacaoService service) {
        this.service = service;
    }

    @PostMapping
    public AvaliacaoFisica cadastrar(@RequestBody AvaliacaoFisica avaliacao) {
        return service.salvar(avaliacao);
    }

    @GetMapping("/aluno/{alunoId}")
    public List<AvaliacaoFisica> listarPorAluno(@PathVariable Long alunoId) {
        return service.listarPorAluno(alunoId);
    }
}
