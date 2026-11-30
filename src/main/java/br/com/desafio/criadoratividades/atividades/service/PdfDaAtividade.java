package br.com.desafio.criadoratividades.atividades.service;

/** CONTRATO dos cards ATV-7 e ATV-8: PDFs para imprimir. Devolve os bytes do arquivo. */
public interface PdfDaAtividade {

    byte[] prova(Long professorId, Long atividadeId);

    byte[] gabarito(Long professorId, Long atividadeId);
}
