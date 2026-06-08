package com.example.academia.controller;

import com.example.academia.model.Aluno;
import com.example.academia.model.Treino;
import com.example.academia.service.AcademiaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/academia")
public class AcademiaController {

    private final AcademiaService academiaService;

    public AcademiaController(AcademiaService academiaService) {
        this.academiaService = academiaService;
    }

    @PostMapping("/alunos")
    public Aluno cadastrarAluno(@RequestBody Aluno aluno) {
        return academiaService.salvarAluno(aluno);
    }

    @PostMapping("/treinos")
    public Treino cadastrarTreino(@RequestBody Treino treino) {
        return academiaService.salvarTreino(treino);
    }

    @GetMapping("/alunos/ativos")
    public List<Aluno> listarAlunosAtivos() {
        return academiaService.listarAlunosAtivos();
    }

    @GetMapping("/alunos/ranking")
    public List<Object[]> obterRankingAlunos() {
        return academiaService.obterRankingAlunos();
    }
}
