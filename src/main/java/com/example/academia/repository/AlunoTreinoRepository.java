package com.example.academia.repository;

import com.example.academia.model.AlunoTreino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface AlunoTreinoRepository extends JpaRepository<AlunoTreino, Long> {

    @Query("SELECT at.aluno, COUNT(at) as conclusoes FROM AlunoTreino at WHERE at.concluido = true GROUP BY at.aluno ORDER BY conclusoes DESC")
    List<Object[]> findRankingAlunos();
}
