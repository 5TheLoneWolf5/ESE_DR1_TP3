package com.example.academia.service;

import com.example.academia.document.AvaliacaoFisica;
import com.example.academia.repository.AvaliacaoFisicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AvaliacaoService {

    private final AvaliacaoFisicaRepository repository;

    public AvaliacaoService(AvaliacaoFisicaRepository repository) {
        this.repository = repository;
    }

    public AvaliacaoFisica salvar(AvaliacaoFisica avaliacao) {
        return repository.save(avaliacao);
    }

    public List<AvaliacaoFisica> listarPorAluno(Long alunoId) {
        return repository.findByAlunoId(alunoId);
    }
}
