package br.com.desafio.criadoratividades.atividades.service;

import br.com.desafio.criadoratividades.atividades.dto.AtividadePublica;
import br.com.desafio.criadoratividades.atividades.dto.AtividadeResponse;
import br.com.desafio.criadoratividades.atividades.dto.AtividadeResumo;
import br.com.desafio.criadoratividades.atividades.dto.GabaritoDaAtividade;
import br.com.desafio.criadoratividades.atividades.dto.LinkPublicoResponse;
import br.com.desafio.criadoratividades.atividades.dto.NovaAtividadeRequest;
import java.util.List;

/**
 * CONTRATO do módulo atividades (cards ATV-3 a ATV-6).
 *
 * <p>Atividade de outro professor responde como inexistente: NaoEncontradoException (404).
 */
public interface AtividadeService {

    AtividadeResponse gerar(Long professorId, NovaAtividadeRequest pedido);

    List<AtividadeResumo> listar(Long professorId);

    AtividadeResponse detalhar(Long professorId, Long atividadeId);

    LinkPublicoResponse linkPublico(Long professorId, Long atividadeId);

    /** Usado pelo módulo envios. Código inexistente: NaoEncontradoException. */
    AtividadePublica buscarPublicaPorCodigo(String codigo);

    /** Usado pelo módulo envios na correção. Código inexistente: NaoEncontradoException. */
    GabaritoDaAtividade buscarGabaritoPorCodigo(String codigo);
}
