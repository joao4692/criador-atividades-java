package br.com.desafio.criadoratividades.ia.client;

/**
 * CONTRATO do card IA-3: envia o prompt ao provedor de IA e devolve o texto da resposta.
 *
 * <p>A chave vem de variável de ambiente. Nenhum teste usa a chave real: os testes usam um
 * servidor HTTP falso.
 */
public interface ClienteDeIa {

    String enviar(String prompt);
}
