package com.example.academia.repository;

import com.example.academia.document.AvaliacaoFisica;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface AvaliacaoFisicaRepository extends MongoRepository<AvaliacaoFisica, String> {
    List<AvaliacaoFisica> findByAlunoId(Long alunoId);
}
