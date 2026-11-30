package br.com.desafio.criadoratividades.atividades.dto;

import java.util.List;

/** Uma questão vista pelo professor, com a resposta certa. */
public record QuestaoResponse(Long id, String enunciado, List<String> alternativas, String respostaCorreta) {}
