package br.com.desafio.criadoratividades.atividades.dto;

import java.util.List;

/** A atividade aberta pelo link público (card ENV-3). Nunca contém o gabarito. */
public record AtividadePublica(String codigo, String titulo, List<QuestaoPublica> questoes) {}
