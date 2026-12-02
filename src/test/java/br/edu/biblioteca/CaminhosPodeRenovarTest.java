package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Fase 2 (caixa-branca): um teste por caminho do conjunto-base de podeRenovar.
 * V(G) = 3. Grafo e caminhos em CAIXA-BRANCA.md.
 * O esperado continua vindo da ESPECIFICAÇÃO (Anexo A), não do código.
 */
class CaminhosPodeRenovarTest {

    private final RegrasBiblioteca regras = new RegrasBiblioteca();

    @Test
    void CB_PR1_renovacoesNegativasLancamExcecao() {
        // Caminho 1-2-7: renovacoesFeitas < 0 -> lança exceção
        assertThrows(IllegalArgumentException.class,
                () -> regras.podeRenovar(TipoUsuario.ALUNO, -1, false, false));
    }

    @Test
    void CB_PR2_professorNoLimiteDeTresRenovacoes() {
        // Caminho 1-3-4-6-7: é professor (ramo "verdadeiro" do ternário)
        // Anexo A: professor renova até 3 vezes -> com 3 feitas não renova mais
        assertFalse(regras.podeRenovar(TipoUsuario.PROFESSOR, 3, false, false));
    }

    @Test
    void CB_PR3_alunoComUmaRenovacao() {
        // Caminho 1-3-5-6-7: não é professor (ramo "falso" do ternário)
        // Anexo A: aluno com 1 renovação ainda pode renovar
        assertTrue(regras.podeRenovar(TipoUsuario.ALUNO, 1, false, false));
    }
}
