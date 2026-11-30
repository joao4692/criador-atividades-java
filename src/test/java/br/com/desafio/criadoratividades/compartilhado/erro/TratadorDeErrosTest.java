package br.com.desafio.criadoratividades.compartilhado.erro;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.http.ProblemDetail;

class TratadorDeErrosTest {

    private final TratadorDeErros tratador = new TratadorDeErros();

    @Test
    void naoEncontradoViraStatus404() {
        ProblemDetail problema = tratador.naoEncontrado(new NaoEncontradoException("Curso 42 não encontrado."));

        assertThat(problema.getStatus()).isEqualTo(404);
        assertThat(problema.getTitle()).isEqualTo("Não encontrado");
        assertThat(problema.getDetail()).isEqualTo("Curso 42 não encontrado.");
    }

    @Test
    void conflitoViraStatus409() {
        ProblemDetail problema = tratador.conflito(new ConflitoException("E-mail já cadastrado."));

        assertThat(problema.getStatus()).isEqualTo(409);
        assertThat(problema.getTitle()).isEqualTo("Conflito");
        assertThat(problema.getDetail()).isEqualTo("E-mail já cadastrado.");
    }

    @Test
    void regraDeNegocioViraStatus422() {
        ProblemDetail problema =
                tratador.regraDeNegocio(new RegraDeNegocioException("No máximo 20 questões por atividade."));

        assertThat(problema.getStatus()).isEqualTo(422);
        assertThat(problema.getTitle()).isEqualTo("Regra de negócio");
        assertThat(problema.getDetail()).isEqualTo("No máximo 20 questões por atividade.");
    }
}
