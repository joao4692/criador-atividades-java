package br.com.desafio.criadoratividades.envios.service;

import br.com.desafio.criadoratividades.atividades.dto.GabaritoDaAtividade;
import br.com.desafio.criadoratividades.envios.dto.Correcao;
import br.com.desafio.criadoratividades.envios.dto.RespostaDoAluno;
import java.util.List;

/** CONTRATO do card ENV-5: compara as respostas do aluno com o gabarito. */
public interface CorretorDeRespostas {

    Correcao corrigir(GabaritoDaAtividade gabarito, List<RespostaDoAluno> respostas);
}
