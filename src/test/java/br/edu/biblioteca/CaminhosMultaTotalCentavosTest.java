package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Fase 2 (caixa-branca): um teste por caminho do conjunto-base de multaTotalCentavos.
 * V(G) = 4. Grafo e caminhos em CAIXA-BRANCA.md.
 * O esperado continua vindo da ESPECIFICAÇÃO (Anexo A), não do código.
 */
class CaminhosMultaTotalCentavosTest {

    private final RegrasBiblioteca regras = new RegrasBiblioteca();

    @Test
    void CB_MT1_listaNulaLancaExcecao() {
        // Caminho 1-2-9: lista == null -> lança exceção
        assertThrows(IllegalArgumentException.class,
                () -> regras.multaTotalCentavos(TipoUsuario.ALUNO, null));
    }

    @Test
    void CB_MT2_naoEntraNoLacoTotalZero() {
        // Caminho 1-3-4-6-8-9: o laço não executa; total não passa do teto
        assertEquals(0, regras.multaTotalCentavos(TipoUsuario.ALUNO, new int[] {}));
    }

    @Test
    void CB_MT3_entraNoLacoAbaixoDoTeto() {
        // Caminho 1-3-4-5-4-6-8-9: o laço executa; total abaixo do teto
        // Pelo código, o laço começa em i = 1: é preciso 2 elementos para entrar nele
        // Anexo A: 5 dias = 500, 12 dias = 1400 -> 1900
        assertEquals(1900, regras.multaTotalCentavos(TipoUsuario.ALUNO, new int[] {5, 12}));
    }

    @Test
    void CB_MT4_entraNoLacoAcimaDoTeto() {
        // Caminho 1-3-4-5-4-6-7-8-9: o laço executa; total passa do teto (ramo "total > 10000")
        // Este ramo não era coberto pela suíte da fase 1
        // Anexo A: 4 x 5000 = 20000, mas o total nunca passa de 10000
        assertEquals(10000, regras.multaTotalCentavos(TipoUsuario.ALUNO, new int[] {30, 30, 30, 30}));
    }
}
