package br.com.desafio.criadoratividades.ia.service;

import br.com.desafio.criadoratividades.ia.dto.PedidoDeQuestoes;
import br.com.desafio.criadoratividades.ia.dto.QuestaoGerada;
import java.util.List;

/**
 * CONTRATO do módulo ia: gera questões a partir de uma ementa.
 *
 * <p>Implementações: GeradorDeQuestoesSimulado (card IA-1, ativo em dev e test) e
 * GeradorDeQuestoesGrok (card IA-5, ativo só por configuração).
 */
public interface GeradorDeQuestoes {

    /** Devolve exatamente {@code pedido.quantidade()} questões do tipo pedido. */
    List<QuestaoGerada> gerar(PedidoDeQuestoes pedido);
}
