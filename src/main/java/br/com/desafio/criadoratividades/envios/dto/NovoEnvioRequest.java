package br.com.desafio.criadoratividades.envios.dto;

import java.util.List;

/** Entrada do POST /publico/atividades/{codigo}/envios (card ENV-4). */
public record NovoEnvioRequest(String nomeAluno, List<RespostaDoAluno> respostas) {}
