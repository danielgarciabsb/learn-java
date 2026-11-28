package org.aprenderjava.concorrencia.threads;

import java.time.Duration;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/** Inicia uma thread de plataforma e coopera com a interrupção. */
public final class ThreadsDePlataforma {

    private ThreadsDePlataforma() {
    }

    /**
     * Executa um Runnable em uma thread de plataforma e aguarda o resultado.
     *
     * @return se a tarefa rodou em outra thread de plataforma
     * @throws InterruptedException se o chamador for interrompido
     */
    public static boolean iniciarTarefa() throws InterruptedException {
        Thread chamador = Thread.currentThread();
        var executouEmOutraThread = new AtomicBoolean();
        Runnable tarefa = () -> executouEmOutraThread.set(
                Thread.currentThread() != chamador && !Thread.currentThread().isVirtual());
        Thread thread = Thread.ofPlatform().daemon().start(tarefa);
        if (!thread.join(Duration.ofSeconds(3))) {
            thread.interrupt();
            throw new IllegalStateException("A tarefa não terminou");
        }
        return executouEmOutraThread.get();
    }

    /**
     * Interrompe uma espera e verifica a restauração do sinal.
     *
     * @return se a tarefa restaurou a interrupção
     * @throws InterruptedException se o chamador for interrompido
     */
    public static boolean interromperTarefa() throws InterruptedException {
        var iniciada = new CountDownLatch(1);
        var bloqueio = new CountDownLatch(1);
        var restaurou = new AtomicBoolean();
        Thread thread = Thread.ofPlatform().daemon().start(() -> {
            iniciada.countDown();
            try {
                bloqueio.await(3, TimeUnit.SECONDS);
            } catch (InterruptedException pedido) {
                Thread.currentThread().interrupt();
                restaurou.set(Thread.currentThread().isInterrupted());
            }
        });
        try {
            if (!iniciada.await(3, TimeUnit.SECONDS)) {
                throw new IllegalStateException("A tarefa não sinalizou o início");
            }
            thread.interrupt();
            if (!thread.join(Duration.ofSeconds(3))) {
                throw new IllegalStateException("A tarefa não terminou após interrupção");
            }
            return restaurou.get();
        } finally {
            bloqueio.countDown();
            thread.interrupt();
        }
    }
}
