package org.aprenderjava.concorrencia.completable;

import org.junit.jupiter.api.Test;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.concorrencia.completable.ComposicaoAssincrona.*;

/** Verifica os resultados do capítulo de CompletableFuture. */
class ComposicaoAssincronaTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        assertEquals("Java 21", combinar());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        assertEquals("resultado padrão", comFallback(CompletableFuture.failedFuture(
                new IllegalArgumentException("dado inválido"))).get(3, TimeUnit.SECONDS));
        assertEquals("ok", comFallback(CompletableFuture.completedFuture("ok")).get(3, TimeUnit.SECONDS));
        var semFallback = comFallback(CompletableFuture.failedFuture(new IllegalStateException("inesperado")));
        assertInstanceOf(IllegalStateException.class,
                assertThrows(ExecutionException.class, () -> semFallback.get(3, TimeUnit.SECONDS)).getCause());
    }
}
