package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;

import org.junit.jupiter.api.Test;

/** Fase 3 (TDD): cada teste entrou ANTES do código que o faz passar. */
class FilaReservasTest {

    private final FilaReservas fila = new FilaReservas();

    // R1
    @Test
    void filaNovaEstaVazia() {
        assertEquals(0, fila.tamanho());
        assertEquals(Optional.empty(), fila.proximo());
    }

    // R2
    @Test
    void reservarAumentaOTamanho() {
        fila.reservar("ana", TipoUsuario.ALUNO);
        assertEquals(1, fila.tamanho());
    }

    // R2
    @Test
    void proximoDevolveERemoveAlunosPorOrdemDeChegada() {
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("bia", TipoUsuario.ALUNO);
        assertEquals(Optional.of("ana"), fila.proximo());
        assertEquals(Optional.of("bia"), fila.proximo());
        assertEquals(0, fila.tamanho());
    }

    // R3
    @Test
    void professoresFicamAFrenteDosAlunosEmOrdemDeChegada() {
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("prof1", TipoUsuario.PROFESSOR);
        fila.reservar("prof2", TipoUsuario.PROFESSOR);
        assertEquals(Optional.of("prof1"), fila.proximo());
        assertEquals(Optional.of("prof2"), fila.proximo());
        assertEquals(Optional.of("ana"), fila.proximo());
    }

    // R4
    @Test
    void visitanteNaoPodeReservar() {
        assertThrows(IllegalStateException.class,
            () -> fila.reservar("vic", TipoUsuario.VISITANTE));
    }
    
    // R5
    @Test
    void usuarioNaoPodeEstarDuasVezesNaFila() {
        fila.reservar("ana", TipoUsuario.ALUNO);
        assertThrows(IllegalStateException.class,
            () -> fila.reservar("ana", TipoUsuario.ALUNO));
    }

    // R6
    @Test
    void filaComportaNoMaximoCincoReservas() {
        fila.reservar("a1", TipoUsuario.ALUNO);
        fila.reservar("a2", TipoUsuario.ALUNO);
        fila.reservar("a3", TipoUsuario.ALUNO);
        fila.reservar("a4", TipoUsuario.ALUNO);
        fila.reservar("a5", TipoUsuario.ALUNO);
        assertEquals(5, fila.tamanho());

        // a 6ª reserva falha mesmo sendo de professor ("de qualquer tipo")
        assertThrows(IllegalStateException.class,
            () -> fila.reservar("prof", TipoUsuario.PROFESSOR));
    }

    // R7
    @Test
    void cancelarRemoveEDevolveTrueOuFalseSeNaoEstava() {
        fila.reservar("ana", TipoUsuario.ALUNO);
        assertTrue(fila.cancelar("ana"));
        assertEquals(0, fila.tamanho());
        assertFalse(fila.cancelar("ana"));
    }

    // R8
    @Test
    void posicaoComecaEmUmEZeroSeNaoEstaNaFila() {
        fila.reservar("ana", TipoUsuario.ALUNO);
        fila.reservar("prof", TipoUsuario.PROFESSOR);
        assertEquals(1, fila.posicao("prof"));
        assertEquals(2, fila.posicao("ana"));
        assertEquals(0, fila.posicao("ze"));
    }
    
    // R8 (validação das entradas)
    @Test
    void usuarioNuloOuEmBrancoOuTipoNuloLancamExcecao() {
        assertThrows(IllegalArgumentException.class, () -> fila.reservar(null, TipoUsuario.ALUNO));
        assertThrows(IllegalArgumentException.class, () -> fila.reservar(" ", TipoUsuario.ALUNO));
        assertThrows(IllegalArgumentException.class, () -> fila.reservar("ana", null));
        assertThrows(IllegalArgumentException.class, () -> fila.posicao(null));
        assertThrows(IllegalArgumentException.class, () -> fila.cancelar(""));
    }
    
}
