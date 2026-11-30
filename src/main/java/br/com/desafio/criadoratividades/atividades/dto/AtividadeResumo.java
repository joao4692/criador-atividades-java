package br.com.desafio.criadoratividades.atividades.dto;

import br.com.desafio.criadoratividades.ia.dto.TipoDeQuestao;
import java.time.Instant;

/** Uma linha da lista de atividades do professor (card ATV-4). */
public record AtividadeResumo(Long id, String titulo, TipoDeQuestao tipo, int quantidade, Instant criadaEm) {}
