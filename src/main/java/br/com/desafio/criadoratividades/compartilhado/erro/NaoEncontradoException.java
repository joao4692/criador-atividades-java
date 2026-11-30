package br.com.desafio.criadoratividades.compartilhado.erro;

/**
 * Algo pedido não existe (ex.: curso 42). Vira resposta 404.
 *
 * <p>Uso: {@code throw new NaoEncontradoException("Curso 42 não encontrado.");}
 */
public class NaoEncontradoException extends RuntimeException {

    public NaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
