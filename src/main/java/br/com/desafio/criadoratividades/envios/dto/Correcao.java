package br.com.desafio.criadoratividades.envios.dto;

/**
 * Resultado da correção automática (card ENV-5).
 *
 * @param acertos questões corrigidas que o aluno acertou
 * @param corrigidas questões corrigidas automaticamente (múltipla escolha e V/F)
 * @param pendentes questões LIVRE, que esperam o professor
 */
public record Correcao(int acertos, int corrigidas, int pendentes) {}
