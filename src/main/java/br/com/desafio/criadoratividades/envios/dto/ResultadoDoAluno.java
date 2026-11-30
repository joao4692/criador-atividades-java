package br.com.desafio.criadoratividades.envios.dto;

import java.time.Instant;

/** Uma linha dos resultados vistos pelo professor (card ENV-6). */
public record ResultadoDoAluno(String nomeAluno, Correcao correcao, Instant enviadoEm) {}
