package br.com.desafio.criadoratividades.cursos.service;

import java.io.InputStream;

/** CONTRATO do card CUR-6: extrai o texto de um PDF de ementa. */
public interface LeitorDeEmenta {

    String lerTexto(InputStream pdf);
}
