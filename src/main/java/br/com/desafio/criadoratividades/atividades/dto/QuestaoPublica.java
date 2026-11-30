package br.com.desafio.criadoratividades.atividades.dto;

import br.com.desafio.criadoratividades.ia.dto.TipoDeQuestao;
import java.util.List;

/** Uma questão vista pelo aluno: SEM a resposta certa. */
public record QuestaoPublica(Long id, String enunciado, List<String> alternativas, TipoDeQuestao tipo) {}
