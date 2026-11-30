package br.com.desafio.criadoratividades.compartilhado.erro;

/**
 * O pedido está bem escrito, mas quebra uma regra do negócio (ex.: mais de 20 questões).
 * Vira resposta 422.
 *
 * <p>Uso: {@code throw new RegraDeNegocioException("No máximo 20 questões por atividade.");}
 */
public class RegraDeNegocioException extends RuntimeException {

    public RegraDeNegocioException(String mensagem) {
        super(mensagem);
    }
}
