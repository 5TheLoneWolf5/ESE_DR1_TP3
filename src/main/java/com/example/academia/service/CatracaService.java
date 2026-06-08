package com.example.academia.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class CatracaService {

    private final StringRedisTemplate redisTemplate;

    public CatracaService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public String gerarToken(Long alunoId) {
        String token = UUID.randomUUID().toString();
        redisTemplate.opsForValue().set("token:" + token, alunoId.toString(), 5, TimeUnit.MINUTES);
        return token;
    }

    public boolean validarToken(String token) {
        return Boolean.TRUE.equals(redisTemplate.hasKey("token:" + token));
    }
}
