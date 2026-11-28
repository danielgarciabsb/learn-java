package org.aprenderjava.concorrencia.forkjoin;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.concorrencia.forkjoin.DividirEConquistar.*;

/** Verifica os resultados do capítulo de Fork/Join. */
class DividirEConquistarTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(10, somar(new long[] {1, 2, 3, 4}));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(1, somar(new long[] {5, -7, 3}));
        assertEquals(0, somar(new long[0]));
    }
}
