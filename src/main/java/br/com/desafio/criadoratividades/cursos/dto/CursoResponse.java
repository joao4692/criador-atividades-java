package br.com.desafio.criadoratividades.cursos.dto;

/** Um curso (matéria) na lista do GET /cursos. */
public record CursoResponse(Long id, String nome) {}
