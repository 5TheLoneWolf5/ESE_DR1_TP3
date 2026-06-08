package com.example.academia.controller;

import com.example.academia.service.CatracaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/catraca")
public class CatracaController {

    private final CatracaService service;

    public CatracaController(CatracaService service) {
        this.service = service;
    }

    @PostMapping("/gerar-token/{alunoId}")
    public String gerarToken(@PathVariable Long alunoId) {
        return service.gerarToken(alunoId);
    }

    @GetMapping("/validar-token/{token}")
    public boolean validarToken(@PathVariable String token) {
        return service.validarToken(token);
    }
}
