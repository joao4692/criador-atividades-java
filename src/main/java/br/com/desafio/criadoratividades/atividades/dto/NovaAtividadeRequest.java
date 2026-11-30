package br.com.desafio.criadoratividades.atividades.dto;

import br.com.desafio.criadoratividades.ia.dto.TipoDeQuestao;

/** Entrada do POST /atividades (card ATV-3): o que o professor escolhe no gerador. */
public record NovaAtividadeRequest(Long cursoId, Long assuntoId, int quantidade, TipoDeQuestao tipo) {}
