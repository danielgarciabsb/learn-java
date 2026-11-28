package org.aprenderjava.concorrencia.sincronizacao;

import java.util.List;
import java.util.Map;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/** Compara interleavings, monitores, atomics, volatile e atualização atômica de mapas. */
public final class EstadoCompartilhado {

    private EstadoCompartilhado() {
    }

    /**
     * Força duas tarefas a ler o mesmo valor antes de escrever.
     *
     * @return valor após a perda de uma atualização
     * @throws InterruptedException se interromper a espera
     * @throws ExecutionException se uma tarefa falhar
     * @throws TimeoutException se o prazo exceder
     */
    public static int perderAtualizacao() throws InterruptedException, ExecutionException, TimeoutException {
        var estado = new ContadorInseguro();
        var leituras = new CyclicBarrier(2);
        Runnable tarefa = () -> {
            int anterior = estado.valor;
            atravessar(leituras);
            estado.valor = anterior + 1;
        };
        executarDuasVezes(tarefa);
        return estado.valor;
    }

    /**
     * Compara um monitor synchronized com um contador atômico.
     *
     * @return contagens do monitor e do contador atômico
     * @throws InterruptedException se interromper a espera
     * @throws ExecutionException se uma tarefa falhar
     * @throws TimeoutException se o prazo exceder
     */
    public static List<Integer> contarComProtecao() throws InterruptedException, ExecutionException, TimeoutException {
        var monitor = new ContadorSincronizado();
        var atomico = new AtomicInteger();
        executarDuasVezes(() -> {
            monitor.incrementar();
            atomico.incrementAndGet();
        });
        return List.of(monitor.valor, atomico.get());
    }

    /**
     * Usa a leitura de um sinal volatile para observar um dado publicado antes dele.
     *
     * @return dado visto pelo leitor após observar a publicação
     * @throws InterruptedException se interromper a espera
     * @throws ExecutionException se uma tarefa falhar
     * @throws TimeoutException se o prazo exceder
     */
    public static int lerPublicacao() throws InterruptedException, ExecutionException, TimeoutException {
        var publicacao = new Publicacao();
        try (var executor = Executors.newFixedThreadPool(2)) {
            var leitor = executor.submit(() -> {
                long inicio = System.nanoTime();
                while (!publicacao.pronta) {
                    if (System.nanoTime() - inicio >= TimeUnit.SECONDS.toNanos(2)) {
                        throw new IllegalStateException("Dado não publicado dentro do prazo");
                    }
                    Thread.onSpinWait();
                }
                return publicacao.dado;
            });
            var escritor = executor.submit(() -> {
                publicacao.dado = 21;
                publicacao.pronta = true;
            });
            escritor.get(3, TimeUnit.SECONDS);
            return leitor.get(3, TimeUnit.SECONDS);
        }
    }

    /**
     * Combina atualizações da mesma chave com merge.
     *
     * @return instantâneo da contagem após as duas tarefas
     * @throws InterruptedException se interromper a espera
     * @throws ExecutionException se uma tarefa falhar
     * @throws TimeoutException se o prazo exceder
     */
    public static Map<String, Integer> contarNoMapa() throws InterruptedException, ExecutionException, TimeoutException {
        var contagem = new ConcurrentHashMap<String, Integer>();
        executarDuasVezes(() -> contagem.merge("Java", 1, Integer::sum));
        return Map.copyOf(contagem);
    }

    /** Estado propositalmente desprotegido para reproduzir uma corrida. */
    private static final class ContadorInseguro {
        private int valor;
    }

    /** Usa o monitor da instância para tornar o incremento indivisível. */
    private static final class ContadorSincronizado {
        private int valor;

        synchronized void incrementar() {
            valor++;
        }
    }

    /** A escrita volatile torna visíveis as escritas anteriores ao leitor do sinal. */
    private static final class Publicacao {
        private int dado;
        private volatile boolean pronta;
    }

    /** Coordena as duas leituras antes de deixar qualquer tarefa escrever. */
    private static void atravessar(CyclicBarrier barreira) {
        try {
            barreira.await(2, TimeUnit.SECONDS);
        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(erro);
        } catch (BrokenBarrierException | TimeoutException erro) {
            throw new IllegalStateException(erro);
        }
    }

    /** Aguarda de forma limitada os dois trabalhos e encerra o pool. */
    private static void executarDuasVezes(Runnable tarefa)
            throws InterruptedException, ExecutionException, TimeoutException {
        try (var executor = Executors.newFixedThreadPool(2)) {
            var primeira = executor.submit(tarefa);
            var segunda = executor.submit(tarefa);
            primeira.get(3, TimeUnit.SECONDS);
            segunda.get(3, TimeUnit.SECONDS);
        }
    }
}
