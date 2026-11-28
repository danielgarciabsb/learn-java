package org.aprenderjava.preview.estruturada;

import java.time.Instant;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/** Agrupa subtarefas sob um escopo com política comum de falha. */
public final class ConcorrenciaEstruturada {

    private ConcorrenciaEstruturada() {
    }

    /**
     * Combina os resultados em um escopo.
     *
     * @return soma dos resultados
     * @throws InterruptedException se a espera for interrompida
     * @throws ExecutionException se uma subtarefa falhar
     * @throws TimeoutException se o prazo vencer
     */
    public static int somar() throws InterruptedException, ExecutionException, TimeoutException {
        try (var escopo = new StructuredTaskScope.ShutdownOnFailure()) {
            var primeiro = escopo.fork(() -> 8);
            var segundo = escopo.fork(() -> 13);
            escopo.joinUntil(Instant.now().plusSeconds(3));
            escopo.throwIfFailed();
            return primeiro.get() + segundo.get();
        }
    }

    /**
     * Provoca falha depois que outra subtarefa já sinalizou seu início.
     *
     * @param interrompeu observador da interrupção
     * @throws InterruptedException se interromper a espera
     * @throws ExecutionException com a causa da falha didática
     * @throws TimeoutException se o prazo vencer
     */
    public static void cancelarAposFalha(AtomicBoolean interrompeu) throws InterruptedException, ExecutionException, TimeoutException {
        var iniciou = new CountDownLatch(1);
        var espera = new CountDownLatch(1);
        try (var escopo = new StructuredTaskScope.ShutdownOnFailure()) {
            escopo.fork(() -> {
                iniciou.countDown();
                try {
                    return espera.await(5, TimeUnit.SECONDS);
                } catch (InterruptedException pedido) {
                    interrompeu.set(true);
                    throw pedido;
                }
            });
            escopo.fork(() -> {
                if (!iniciou.await(2, TimeUnit.SECONDS)) {
                    throw new IllegalStateException("A tarefa irmã não iniciou");
                }
                throw new IllegalArgumentException("falha didática");
            });
            escopo.joinUntil(Instant.now().plusSeconds(4));
            escopo.throwIfFailed();
        }
    }
}
