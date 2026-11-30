package br.com.desafio.criadoratividades.atividades.dto;

import br.com.desafio.criadoratividades.ia.dto.TipoDeQuestao;
import java.util.Map;

/**
 * As respostas certas de uma atividade, usadas na correção (card ENV-5). Nunca vai para o aluno.
 *
 * @param respostaCorretaPorQuestao chave: id da questão; valor: resposta certa
 */
public record GabaritoDaAtividade(
        Long atividadeId, TipoDeQuestao tipo, Map<Long, String> respostaCorretaPorQuestao) {}
