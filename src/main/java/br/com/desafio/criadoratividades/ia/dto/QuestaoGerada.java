package br.com.desafio.criadoratividades.ia.dto;

import java.util.List;

/**
 * Uma questão gerada.
 *
 * @param enunciado a pergunta
 * @param alternativas opções de resposta (vazia em questão LIVRE; "Verdadeiro" e "Falso" em V/F)
 * @param respostaCorreta a alternativa certa, ou uma resposta esperada em questão LIVRE
 * @param tipo tipo da questão
 */
public record QuestaoGerada(
        String enunciado, List<String> alternativas, String respostaCorreta, TipoDeQuestao tipo) {}
