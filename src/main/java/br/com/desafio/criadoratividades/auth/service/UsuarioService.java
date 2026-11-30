package br.com.desafio.criadoratividades.auth.service;

import br.com.desafio.criadoratividades.auth.dto.CadastroRequest;
import br.com.desafio.criadoratividades.auth.dto.LoginRequest;
import br.com.desafio.criadoratividades.auth.dto.TokenResponse;
import br.com.desafio.criadoratividades.auth.dto.UsuarioResponse;

/**
 * CONTRATO do módulo auth (cards AUTH-5, AUTH-6 e AUTH-8).
 *
 * <p>Nas rotas protegidas, o id do professor logado chega ao controller por
 * {@code @AuthenticationPrincipal Long professorId}, colocado pelo filtro do card AUTH-7.
 */
public interface UsuarioService {

    /** E-mail já usado: ConflitoException (409). */
    UsuarioResponse cadastrar(CadastroRequest pedido);

    /** E-mail ou senha errados: a mesma resposta 401 para os dois casos. */
    TokenResponse login(LoginRequest pedido);

    /** Id inexistente: NaoEncontradoException (404). */
    UsuarioResponse buscarPorId(Long id);
}
