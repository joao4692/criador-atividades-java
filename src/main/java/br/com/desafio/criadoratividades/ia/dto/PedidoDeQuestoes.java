package br.com.desafio.criadoratividades.ia.dto;

/**
 * O que o módulo atividades pede ao gerador.
 *
 * @param assunto título do assunto da ementa (ex.: "Laços de repetição")
 * @param ementa texto da ementa do curso, que a IA usa como base
 * @param quantidade quantas questões gerar
 * @param tipo tipo de todas as questões da atividade
 */
public record PedidoDeQuestoes(String assunto, String ementa, int quantidade, TipoDeQuestao tipo) {}
