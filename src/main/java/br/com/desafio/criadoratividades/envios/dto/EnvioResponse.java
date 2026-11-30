package br.com.desafio.criadoratividades.envios.dto;

/** Saída do envio de respostas: o aluno já vê a nota das questões corrigidas. */
public record EnvioResponse(Long id, Correcao correcao) {}
