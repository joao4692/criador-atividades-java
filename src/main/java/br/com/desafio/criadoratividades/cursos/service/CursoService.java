package br.com.desafio.criadoratividades.cursos.service;

import br.com.desafio.criadoratividades.cursos.dto.AssuntoResponse;
import br.com.desafio.criadoratividades.cursos.dto.CursoImportadoResponse;
import br.com.desafio.criadoratividades.cursos.dto.CursoResponse;
import br.com.desafio.criadoratividades.cursos.dto.EmentaDoAssunto;
import java.io.InputStream;
import java.util.List;

/** CONTRATO do módulo cursos (cards CUR-4, CUR-5 e CUR-8). */
public interface CursoService {

    List<CursoResponse> listar();

    /** Curso inexistente: NaoEncontradoException (404). */
    List<AssuntoResponse> listarAssuntos(Long cursoId);

    /** Usado pelo módulo atividades. Curso ou assunto inexistente: NaoEncontradoException. */
    EmentaDoAssunto buscarEmentaDoAssunto(Long cursoId, Long assuntoId);

    CursoImportadoResponse importar(String nome, InputStream pdf);
}
