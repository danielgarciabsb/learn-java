package org.aprenderjava.concorrencia.threads;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.concorrencia.threads.ThreadsDePlataforma.*;

/** Verifica os resultados do capítulo de Threads, Runnable e interrupção. */
class ThreadsDePlataformaTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws InterruptedException {
        assertTrue(iniciarTarefa());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws InterruptedException {
        assertTrue(interromperTarefa());
    }
}
