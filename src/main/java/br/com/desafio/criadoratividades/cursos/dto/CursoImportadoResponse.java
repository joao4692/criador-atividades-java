package br.com.desafio.criadoratividades.cursos.dto;

import java.util.List;

/** Saída do POST /cursos/importar (card CUR-8). */
public record CursoImportadoResponse(Long id, String nome, List<AssuntoResponse> assuntos) {}
