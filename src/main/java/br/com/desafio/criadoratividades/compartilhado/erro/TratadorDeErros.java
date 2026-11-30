package br.com.desafio.criadoratividades.compartilhado.erro;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Transforma as exceções da aplicação em respostas no formato Problem Details (RFC 9457).
 *
 * <p>Os erros do próprio Spring (validação, JSON inválido, rota inexistente) já saem no
 * mesmo formato pela classe mãe. Os alunos não precisam mexer aqui: basta lançar uma das
 * exceções deste pacote.
 */
@RestControllerAdvice
public class TratadorDeErros extends ResponseEntityExceptionHandler {

    @ExceptionHandler(NaoEncontradoException.class)
    ProblemDetail naoEncontrado(NaoEncontradoException erro) {
        return problema(HttpStatus.NOT_FOUND, "Não encontrado", erro);
    }

    @ExceptionHandler(ConflitoException.class)
    ProblemDetail conflito(ConflitoException erro) {
        return problema(HttpStatus.CONFLICT, "Conflito", erro);
    }

    @ExceptionHandler(RegraDeNegocioException.class)
    ProblemDetail regraDeNegocio(RegraDeNegocioException erro) {
        return problema(HttpStatus.UNPROCESSABLE_CONTENT, "Regra de negócio", erro);
    }

    private static ProblemDetail problema(HttpStatus status, String titulo, RuntimeException erro) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(status, erro.getMessage());
        problema.setTitle(titulo);
        return problema;
    }
}
