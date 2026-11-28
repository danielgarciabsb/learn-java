package org.aprenderjava.concorrencia.saturacao;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/** Mostra duas respostas de um pool com limite de workers e de tarefas na fila. */
public final class SaturacaoDoPool {

    private SaturacaoDoPool() {
    }

    /**
     * Submete uma terceira tarefa a um pool cuja política responde com rejeição.
     *
     * @throws RejectedExecutionException quando o pool está cheio
     * @throws InterruptedException se o chamador for interrompido
     * @throws ExecutionException se uma tarefa falhar
     * @throws TimeoutException se a espera ultrapassar o prazo
     */
    public static void rejeitarExcedente() throws InterruptedException, ExecutionException, TimeoutException {
        submeterComPoolCheio(new ThreadPoolExecutor.AbortPolicy());
    }

    /**
     * Submete o mesmo trabalho com uma política que usa a thread chamadora.
     *
     * @return a thread que realmente executou a terceira tarefa
     * @throws InterruptedException se o chamador for interrompido
     * @throws ExecutionException se uma tarefa falhar
     * @throws TimeoutException se a espera ultrapassar o prazo
     */
    public static Thread executarNoChamador() throws InterruptedException, ExecutionException, TimeoutException {
        return submeterComPoolCheio(new ThreadPoolExecutor.CallerRunsPolicy());
    }

    /** Mantém o worker ocupado enquanto enche a fila e submete uma tarefa excedente. */
    private static Thread submeterComPoolCheio(RejectedExecutionHandler politica)
            throws InterruptedException, ExecutionException, TimeoutException {
        var liberarWorker = new CountDownLatch(1);
        try (var executor = new ThreadPoolExecutor(1, 1, 0, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(1), politica)) {
            try {
                executor.submit(() -> {
                    liberarWorker.await();
                    return null;
                });
                executor.submit(() -> 21);
                // A primeira tarefa ocupa o único worker e a segunda preenche a fila.
                return executor.submit(() -> Thread.currentThread()).get(3, TimeUnit.SECONDS);
            } finally {
                liberarWorker.countDown();
            }
        }
    }
}
