package br.com.desafio.criadoratividades.auth.service;

/** CONTRATO do card AUTH-3: hash de senha (BCrypt). A senha pura nunca é guardada. */
public interface SenhaService {

    String gerarHash(String senha);

    boolean confere(String senha, String hash);
}
