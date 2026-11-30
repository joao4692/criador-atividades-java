package br.com.desafio.criadoratividades.ia.service;

import br.com.desafio.criadoratividades.ia.dto.QuestaoGerada;
import java.util.List;

/**
 * CONTRATO do card IA-4: converte o JSON devolvido pela IA em questões.
 *
 * <p>JSON inválido ou questão incompleta: lançar RegraDeNegocioException com mensagem clara.
 */
public interface LeitorDeResposta {

    List<QuestaoGerada> ler(String json);
}
