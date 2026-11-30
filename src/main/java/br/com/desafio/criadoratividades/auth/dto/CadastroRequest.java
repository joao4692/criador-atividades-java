package br.com.desafio.criadoratividades.auth.dto;

/** Entrada do POST /auth/cadastro (card AUTH-5). */
public record CadastroRequest(String nome, String email, String senha) {}
