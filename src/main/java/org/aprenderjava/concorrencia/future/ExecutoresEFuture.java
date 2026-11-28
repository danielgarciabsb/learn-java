package org.aprenderjava.concorrencia.future;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/** Envia uma tarefa para um executor e observa sucesso, falha, timeout e cancelamento. */
public final class ExecutoresEFuture {

    private ExecutoresEFuture() {
    }

    /**
     * Calcula em um executor e usa get e resultNow após a conclusão.
     *
     * @return valores obtidos pelos dois métodos do Future
     * @throws InterruptedException se a espera for interrompida
     * @throws ExecutionException se o cálculo falhar
     * @throws TimeoutException se o cálculo ultrapassar o prazo
     */
    public static List<Integer> calcular() throws InterruptedException, ExecutionException, TimeoutException {
        try (var executor = Executors.newSingleThreadExecutor()) {
            Callable<Integer> calculo = () -> 3 * 7;
            Future<Integer> resultado = executor.submit(calculo);
            int valor = resultado.get(3, TimeUnit.SECONDS);
            return List.of(valor, resultado.resultNow());
        }
    }

    /**
     * Mostra como get encapsula uma exceção da tarefa.
     *
     * @throws InterruptedException se a espera for interrompida
     * @throws ExecutionException com a falha causada pela tarefa
     * @throws TimeoutException se a espera ultrapassar o prazo
     */
    public static void propagarFalha() throws InterruptedException, ExecutionException, TimeoutException {
        try (var executor = Executors.newSingleThreadExecutor()) {
            executor.submit(() -> { throw new IllegalStateException("falha no cálculo"); })
                    .get(3, TimeUnit.SECONDS);
        }
    }

    /**
     * Separa o timeout da espera do cancelamento da tarefa.
     *
     * @return se a tarefa continuou ativa após timeout e foi cancelada explicitamente
     * @throws InterruptedException se a espera for interrompida
     * @throws ExecutionException se a tarefa falhar
     */
    public static boolean expirarECancelar() throws InterruptedException, ExecutionException {
        var iniciada = new CountDownLatch(1);
        var liberar = new CountDownLatch(1);
        try (var executor = Executors.newSingleThreadExecutor()) {
            Future<Boolean> futuro = executor.submit(() -> {
                iniciada.countDown();
                return liberar.await(5, TimeUnit.SECONDS);
            });
            try {
                if (!iniciada.await(2, TimeUnit.SECONDS)) {
                    throw new IllegalStateException("A tarefa não iniciou");
                }
                futuro.get(0, TimeUnit.NANOSECONDS);
                return false;
            } catch (TimeoutException prazo) {
                if (futuro.isDone() || !futuro.cancel(true)) {
                    return false;
                }
                try {
                    futuro.get();
                    return false;
                } catch (CancellationException cancelada) {
                    return futuro.state() == Future.State.CANCELLED;
                }
            } finally {
                liberar.countDown();
            }
        }
    }
}
