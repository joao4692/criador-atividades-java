package br.com.desafio.criadoratividades.cursos.service;

import br.com.desafio.criadoratividades.cursos.dto.AssuntoExtraido;
import java.util.List;

/** CONTRATO do card CUR-7: encontra os assuntos (tópicos) no texto de uma ementa. */
public interface ExtratorDeAssuntos {

    List<AssuntoExtraido> extrair(String textoDaEmenta);
}
