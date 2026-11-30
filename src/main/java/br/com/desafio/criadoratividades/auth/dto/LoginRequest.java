package br.com.desafio.criadoratividades.auth.dto;

/** Entrada do POST /auth/login (card AUTH-6). */
public record LoginRequest(String email, String senha) {}
