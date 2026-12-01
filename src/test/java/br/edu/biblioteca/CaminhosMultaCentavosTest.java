package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Fase 2 (caixa-branca): um teste por caminho do conjunto-base de multaCentavos.
 * V(G) = 3. Grafo e caminhos em CAIXA-BRANCA.md.
 * O esperado continua vindo da ESPECIFICAÇÃO (Anexo A), não do código.
 */
class CaminhosMultaCentavosTest {

    private final RegrasBiblioteca regras = new RegrasBiblioteca();

    @Test
    void CB_MC1_naoProfessorAteOnzeDias() {
        // Caminho 1-3-4-6: não é professor; dias <= 11 (ramo "multa = dias * 100")
        assertEquals(500, regras.multaCentavos(TipoUsuario.ALUNO, 5));
    }

    @Test
    void CB_MC2_naoProfessorMaisDeOnzeDias() {
        // Caminho 1-3-5-6: não é professor; dias > 11 (ramo "1000 + (dias - 10) * 200")
        // Anexo A: 10 x 100 + 2 x 200 = 1400
        assertEquals(1400, regras.multaCentavos(TipoUsuario.ALUNO, 12));
    }

    @Test
    void CB_MC3_professorComCarencia() {
        // Caminho 1-2-3-4-6: é professor (desconta a carência); depois dias <= 11
        // Anexo A: 8 dias - 3 de carência = 5 dias cobrados = 500
        assertEquals(500, regras.multaCentavos(TipoUsuario.PROFESSOR, 8));
    }
}
