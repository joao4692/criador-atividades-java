package br.com.desafio.criadoratividades.ia.service;

import br.com.desafio.criadoratividades.ia.dto.PedidoDeQuestoes;

/** CONTRATO do card IA-2: monta o texto enviado à IA, pedindo a resposta em JSON. */
public interface MontadorDePrompt {

    String montar(PedidoDeQuestoes pedido);
}
