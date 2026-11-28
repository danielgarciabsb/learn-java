package org.aprenderjava.concorrencia.deadlock;

import java.lang.management.ManagementFactory;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;
import java.util.concurrent.locks.ReentrantLock;

/** Demonstra um ciclo de espera entre duas threads e o evita com ordem global de locks. */
public final class Deadlock {

    private Deadlock() {
    }

    /**
     * Provoca e detecta um deadlock somente quando esta classe é lançada diretamente.
     *
     * @param argumentos argumentos do processo de demonstração
     * @throws InterruptedException se a espera for interrompida
     */
    public static void main(String[] argumentos) throws InterruptedException {
        var a = new ReentrantLock();
        var b = new ReentrantLock();
        var primeirosLocks = new CountDownLatch(2);
        Thread primeira = Thread.ofPlatform().daemon().start(() -> bloquear(a, b, primeirosLocks));
        Thread segunda = Thread.ofPlatform().daemon().start(() -> bloquear(b, a, primeirosLocks));
        if (!primeirosLocks.await(3, TimeUnit.SECONDS)) {
            throw new IllegalStateException("As threads não adquiriram os primeiros locks");
        }
        var monitor = ManagementFactory.getThreadMXBean();
        long limite = System.nanoTime() + TimeUnit.SECONDS.toNanos(4);
        while (System.nanoTime() - limite < 0) {
            long[] encontrados = monitor.findDeadlockedThreads();
            if (encontrados != null
                    && Arrays.stream(encontrados).anyMatch(id -> id == primeira.threadId())
                    && Arrays.stream(encontrados).anyMatch(id -> id == segunda.threadId())) {
                System.out.println("deadlock detectado nas duas threads");
                return;
            }
            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(5));
        }
        throw new IllegalStateException("O ciclo não foi detectado dentro do prazo");
    }

    /**
     * Executa duas operações que adquirem os locks em uma mesma ordem.
     *
     * @return total de operações concluídas
     * @throws InterruptedException se a espera for interrompida
     * @throws ExecutionException se uma operação falhar
     * @throws TimeoutException se a espera ultrapassar o prazo
     */
    public static int executarEmOrdem() throws InterruptedException, ExecutionException, TimeoutException {
        var a = new ReentrantLock();
        var b = new ReentrantLock();
        var prontas = new CountDownLatch(2);
        var concluidas = new AtomicInteger();
        Callable<Integer> operacao = () -> {
            prontas.countDown();
            if (!prontas.await(2, TimeUnit.SECONDS)) {
                throw new IllegalStateException("A operação par não iniciou");
            }
            a.lockInterruptibly();
            try {
                b.lockInterruptibly();
                try {
                    return concluidas.incrementAndGet();
                } finally {
                    b.unlock();
                }
            } finally {
                a.unlock();
            }
        };
        var executor = Executors.newFixedThreadPool(2);
        try {
            var primeira = executor.submit(operacao);
            var segunda = executor.submit(operacao);
            return Math.max(primeira.get(3, TimeUnit.SECONDS), segunda.get(3, TimeUnit.SECONDS));
        } finally {
            executor.shutdownNow();
        }
    }

    /** Segura o primeiro lock antes de aguardar o segundo na ordem recebida. */
    private static void bloquear(ReentrantLock primeiro, ReentrantLock segundo, CountDownLatch prontos) {
        primeiro.lock();
        try {
            prontos.countDown();
            if (prontos.await(3, TimeUnit.SECONDS)) {
                segundo.lock();
                try {
                    throw new IllegalStateException("A segunda aquisição deveria bloquear");
                } finally {
                    segundo.unlock();
                }
            }
        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
        } finally {
            primeiro.unlock();
        }
    }
}
