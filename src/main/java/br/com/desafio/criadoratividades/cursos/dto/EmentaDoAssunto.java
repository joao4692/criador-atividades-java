package br.com.desafio.criadoratividades.cursos.dto;

/** O que o módulo atividades precisa para pedir questões à IA sobre um assunto. */
public record EmentaDoAssunto(Long cursoId, String curso, Long assuntoId, String assunto, String ementa) {}
