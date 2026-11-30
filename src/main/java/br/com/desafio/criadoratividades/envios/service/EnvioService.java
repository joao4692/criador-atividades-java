package br.com.desafio.criadoratividades.envios.service;

import br.com.desafio.criadoratividades.envios.dto.EnvioResponse;
import br.com.desafio.criadoratividades.envios.dto.NovoEnvioRequest;
import br.com.desafio.criadoratividades.envios.dto.ResultadoDoAluno;
import java.util.List;

/** CONTRATO do módulo envios (cards ENV-4 e ENV-6). */
public interface EnvioService {

    EnvioResponse enviar(String codigo, NovoEnvioRequest pedido);

    /** Atividade de outro professor: NaoEncontradoException (404). */
    List<ResultadoDoAluno> resultados(Long professorId, Long atividadeId);
}
