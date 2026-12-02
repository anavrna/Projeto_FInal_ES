package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

/**
 * Fase 2 (caixa-branca): testes para cobrir os 2 ramos de podeEmprestar
 * que a suíte da fase 1 não exercitava (ver CAIXA-BRANCA.md, seção de cobertura).
 *
 * Condição no código:  ativos <= limite  &&  ( multa < 1000  ||  !possuiAtraso )
 * O esperado continua vindo da ESPECIFICAÇÃO (Anexo A), não do código.
 */
class CoberturaRamosPodeEmprestarTest {

    private final RegrasBiblioteca regras = new RegrasBiblioteca();

    @Test
    void CR_PE1_ativosAcimaDoLimite() {
        // Ramo "falso" de  ativos <= limite : a fase 1 só ia até ativos = limite
        // Anexo A: aluno com 4 empréstimos (limite 3) não pode emprestar
        assertFalse(regras.podeEmprestar(TipoUsuario.ALUNO, 4, 0, false));
    }

    @Test
    void CR_PE2_multaNoLimiteComAtraso() {
        // Ramo "falso" de  !possuiAtraso : só é avaliado quando  multa < 1000  é falso
        // Anexo A: com empréstimo em atraso não pode emprestar
        assertFalse(regras.podeEmprestar(TipoUsuario.ALUNO, 0, 1000, true));
    }
}
