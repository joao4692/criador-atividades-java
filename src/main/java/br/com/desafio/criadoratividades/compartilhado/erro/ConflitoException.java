package br.com.desafio.criadoratividades.compartilhado.erro;

/**
 * O pedido conflita com algo que já existe (ex.: e-mail já cadastrado). Vira resposta 409.
 *
 * <p>Uso: {@code throw new ConflitoException("E-mail já cadastrado.");}
 */
public class ConflitoException extends RuntimeException {

    public ConflitoException(String mensagem) {
        super(mensagem);
    }
}
