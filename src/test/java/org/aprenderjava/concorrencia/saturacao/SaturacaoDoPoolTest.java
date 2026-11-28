package org.aprenderjava.concorrencia.saturacao;

import java.util.concurrent.RejectedExecutionException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Verifica o tratamento de tarefas que excedem a capacidade do executor. */
class SaturacaoDoPoolTest {

    /** A terceira tarefa é rejeitada porque não há worker nem espaço na fila. */
    @Test
    void abortPolicyRejeitaExcedente() {
        assertThrows(RejectedExecutionException.class, SaturacaoDoPool::rejeitarExcedente);
    }

    /** A política alternativa põe o trabalho excedente na thread que o submeteu. */
    @Test
    void solucaoDoExercicio() throws Exception {
        assertSame(Thread.currentThread(), SaturacaoDoPool.executarNoChamador());
    }
}
