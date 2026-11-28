package org.aprenderjava.preview.estruturada;

import org.junit.jupiter.api.Test;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.preview.estruturada.ConcorrenciaEstruturada.*;

/** Verifica os resultados do capítulo de Structured Concurrency (Java 21 preview). */
class ConcorrenciaEstruturadaTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        assertEquals(21, somar());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        var observador = new AtomicBoolean();
        var erro = assertThrows(ExecutionException.class, () -> cancelarAposFalha(observador));
        assertEquals("falha didática", erro.getCause().getMessage());
        assertTrue(observador.get());
    }
}
