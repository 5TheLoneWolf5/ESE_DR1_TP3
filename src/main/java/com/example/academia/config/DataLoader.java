package com.example.academia.config;

import com.example.academia.model.Instrutor;
import com.example.academia.model.Plano;
import com.example.academia.repository.InstrutorRepository;
import com.example.academia.repository.PlanoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.Arrays;

@Configuration
public class DataLoader implements CommandLineRunner {

    private final PlanoRepository planoRepository;
    private final InstrutorRepository instrutorRepository;

    public DataLoader(PlanoRepository planoRepository, InstrutorRepository instrutorRepository) {
        this.planoRepository = planoRepository;
        this.instrutorRepository = instrutorRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Plano basico = new Plano(null, "Básico", new BigDecimal("100.00"), null);
        Plano premium = new Plano(null, "Premium", new BigDecimal("200.00"), null);
        planoRepository.saveAll(Arrays.asList(basico, premium));

        Instrutor i1 = new Instrutor(null, "João Silva", "123456-G/SP", null);
        Instrutor i2 = new Instrutor(null, "Maria Oliveira", "654321-G/RJ", null);
        instrutorRepository.saveAll(Arrays.asList(i1, i2));

        System.out.println("Dados iniciais carregados.");
    }
}
