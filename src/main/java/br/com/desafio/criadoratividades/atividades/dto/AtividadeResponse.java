package br.com.desafio.criadoratividades.atividades.dto;

import br.com.desafio.criadoratividades.ia.dto.TipoDeQuestao;
import java.util.List;

/** Uma atividade completa, vista pelo professor que a criou. */
public record AtividadeResponse(Long id, String titulo, TipoDeQuestao tipo, List<QuestaoResponse> questoes) {}
