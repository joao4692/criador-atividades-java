package br.com.desafio.criadoratividades.cursos.dto;

/** Um assunto (tópico) da ementa, na lista do GET /cursos/{id}/assuntos. */
public record AssuntoResponse(Long id, String titulo) {}
