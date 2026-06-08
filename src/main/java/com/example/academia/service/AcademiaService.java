package com.example.academia.service;

import com.example.academia.model.Aluno;
import com.example.academia.model.Treino;
import com.example.academia.repository.AlunoRepository;
import com.example.academia.repository.AlunoTreinoRepository;
import com.example.academia.repository.TreinoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AcademiaService {

    private final AlunoRepository alunoRepository;
    private final TreinoRepository treinoRepository;
    private final AlunoTreinoRepository alunoTreinoRepository;

    public AcademiaService(AlunoRepository alunoRepository, TreinoRepository treinoRepository, AlunoTreinoRepository alunoTreinoRepository) {
        this.alunoRepository = alunoRepository;
        this.treinoRepository = treinoRepository;
        this.alunoTreinoRepository = alunoTreinoRepository;
    }

    public Aluno salvarAluno(Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    public Treino salvarTreino(Treino treino) {
        return treinoRepository.save(treino);
    }

    public List<Aluno> listarAlunosAtivos() {
        return alunoRepository.findByAtivoTrue();
    }

    public List<Object[]> obterRankingAlunos() {
        return alunoTreinoRepository.findRankingAlunos();
    }
}
