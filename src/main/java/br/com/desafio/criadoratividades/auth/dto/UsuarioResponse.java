package br.com.desafio.criadoratividades.auth.dto;

/** Dados públicos de um professor. A senha nunca aparece aqui. */
public record UsuarioResponse(Long id, String nome, String email) {}
