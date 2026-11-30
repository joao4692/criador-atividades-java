package br.com.desafio.criadoratividades.auth.service;

import java.util.Optional;

/** CONTRATO do card AUTH-4: token de acesso (JWT) que carrega o id do professor. */
public interface TokenService {

    String gerar(Long usuarioId);

    /** Id do professor se o token for válido; vazio se for inválido, adulterado ou expirado. */
    Optional<Long> validar(String token);
}
