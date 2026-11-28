package org.aprenderjava.padroes.comportamentais.state;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.comportamentais.state.State.*;

/** Verifica os resultados do capítulo de State. */
class StateTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("confirmada", confirmar());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertTrue(confirmarDuasVezes());
    }
}
