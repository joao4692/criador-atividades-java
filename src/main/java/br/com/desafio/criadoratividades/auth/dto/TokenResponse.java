package br.com.desafio.criadoratividades.auth.dto;

/** Saída do POST /auth/login: o token para o cabeçalho "Authorization: Bearer ...". */
public record TokenResponse(String token) {}
