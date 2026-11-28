package org.aprenderjava.concorrencia.virtuais;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.concorrencia.virtuais.ThreadsVirtuais.*;

/** Verifica os resultados do capítulo de Threads virtuais. */
class ThreadsVirtuaisTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        assertTrue(executarEmVirtuais());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        assertEquals(1, limitarAcesso());
    }
}
