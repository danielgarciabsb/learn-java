package org.aprenderjava.concorrencia.virtuais;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/** Executa tarefas independentes em threads virtuais do Java 21. */
public final class ThreadsVirtuais {

    private ThreadsVirtuais() {
    }

    /**
     * Obtém as threads de duas tarefas e compara sua identidade.
     *
     * @return se as tarefas rodaram em threads virtuais distintas
     * @throws InterruptedException se a espera for interrompida
     * @throws ExecutionException se uma tarefa falhar
     * @throws TimeoutException se a espera ultrapassar o prazo
     */
    public static boolean executarEmVirtuais() throws InterruptedException, ExecutionException, TimeoutException {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var primeira = executor.submit(Thread::currentThread);
            var segunda = executor.submit(Thread::currentThread);
            Thread a = primeira.get(3, TimeUnit.SECONDS);
            Thread b = segunda.get(3, TimeUnit.SECONDS);
            return a.isVirtual() && b.isVirtual() && a != b;
        }
    }

    /**
     * Usa um semáforo para limitar o recurso, mantendo duas threads virtuais.
     *
     * @return número máximo de tarefas na região protegida
     * @throws InterruptedException se a espera for interrompida
     * @throws ExecutionException se uma tarefa falhar
     * @throws TimeoutException se a espera ultrapassar o prazo
     */
    public static int limitarAcesso() throws InterruptedException, ExecutionException, TimeoutException {
        var permissoes = new Semaphore(1);
        var prontas = new CountDownLatch(2);
        var ativas = new AtomicInteger();
        var pico = new AtomicInteger();
        Callable<Void> tarefa = () -> {
            prontas.countDown();
            if (!prontas.await(2, TimeUnit.SECONDS) || !permissoes.tryAcquire(2, TimeUnit.SECONDS)) {
                throw new IllegalStateException("Recurso indisponível no prazo");
            }
            try {
                int atual = ativas.incrementAndGet();
                pico.accumulateAndGet(atual, Math::max);
            } finally {
                ativas.decrementAndGet();
                permissoes.release();
            }
            return null;
        };
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var primeira = executor.submit(tarefa);
            var segunda = executor.submit(tarefa);
            primeira.get(3, TimeUnit.SECONDS);
            segunda.get(3, TimeUnit.SECONDS);
            return pico.get();
        }
    }
}
