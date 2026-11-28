package org.aprenderjava.concorrencia.livelock;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;

/** Reproduz tentativas simultâneas que cedem os locks sem concluir trabalho. */
public final class Livelock {

    private Livelock() {
    }

    /**
     * Executa três rodadas em que cada thread precisa adquirir os mesmos dois locks.
     *
     * @return número total de tentativas em que os dois locks foram adquiridos
     * @throws InterruptedException se o chamador for interrompido
     * @throws ExecutionException se uma thread falhar
     * @throws TimeoutException se o exemplo ultrapassar o prazo
     */
    public static int tentarEmSincronia() throws InterruptedException, ExecutionException, TimeoutException {
        var a = new ReentrantLock();
        var b = new ReentrantLock();
        var fase = new CyclicBarrier(2);
        try (var executor = Executors.newFixedThreadPool(2)) {
            var primeira = executor.submit(() -> tentar(a, b, fase));
            var segunda = executor.submit(() -> tentar(b, a, fase));
            return primeira.get(5, TimeUnit.SECONDS) + segunda.get(5, TimeUnit.SECONDS);
        }
    }

    /** Realiza cada tentativa com os dois primeiros locks ainda ocupados. */
    private static int tentar(ReentrantLock primeiro, ReentrantLock segundo, CyclicBarrier fase)
            throws InterruptedException, BrokenBarrierException, TimeoutException {
        int concluidas = 0;
        for (int rodada = 0; rodada < 3; rodada++) {
            primeiro.lockInterruptibly();
            try {
                fase.await(3, TimeUnit.SECONDS);
                if (segundo.tryLock()) {
                    try {
                        concluidas++;
                    } finally {
                        segundo.unlock();
                    }
                }
                fase.await(3, TimeUnit.SECONDS);
            } finally {
                primeiro.unlock();
            }
        }
        return concluidas;
    }
}
