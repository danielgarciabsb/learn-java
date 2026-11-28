package org.aprenderjava.concorrencia.future;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.concurrent.ExecutionException;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.concorrencia.future.ExecutoresEFuture.*;

/** Verifica os resultados do capítulo de Executores, Callable e Future. */
class ExecutoresEFutureTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        assertEquals(List.of(21, 21), calcular());
        assertInstanceOf(IllegalStateException.class, assertThrows(ExecutionException.class,
                ExecutoresEFuture::propagarFalha).getCause());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        assertTrue(expirarECancelar());
    }
}
