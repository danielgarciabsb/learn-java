package org.aprenderjava.concorrencia.starvation;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/** Demonstra o esgotamento de workers quando uma tarefa espera outra do mesmo pool. */
public final class Starvation {

    private Starvation() {
    }

    /**
     * Ocupa o único worker do executor e verifica se a tarefa dependente pode terminar.
     *
     * @return se o prazo imediato expirou enquanto a tarefa dependente aguardava o worker
     * @throws InterruptedException se o chamador for interrompido
     * @throws ExecutionException se uma tarefa falhar
     * @throws TimeoutException se a demonstração ultrapassar o prazo do chamador
     */
    public static boolean verificarEsperaNoMesmoPool()
            throws InterruptedException, ExecutionException, TimeoutException {
        try (var executor = Executors.newSingleThreadExecutor()) {
            var tarefaPrincipal = executor.submit(() -> {
                var dependente = executor.submit(() -> 21);
                try {
                    dependente.get(0, TimeUnit.NANOSECONDS);
                    return false;
                } catch (TimeoutException prazo) {
                    return true;
                }
            });
            return tarefaPrincipal.get(3, TimeUnit.SECONDS);
        }
    }

    /**
     * Encadeia duas etapas no mesmo worker e espera o resultado do lado de fora do pool.
     *
     * @return o valor calculado pelas duas etapas
     * @throws InterruptedException se o chamador for interrompido
     * @throws ExecutionException se uma etapa falhar
     * @throws TimeoutException se o cálculo ultrapassar o prazo
     */
    public static int encadearSemBloquear() throws InterruptedException, ExecutionException, TimeoutException {
        try (var executor = Executors.newSingleThreadExecutor()) {
            var resultado = CompletableFuture.supplyAsync(() -> 20, executor)
                    .thenApplyAsync(valor -> valor + 1, executor);
            return resultado.get(3, TimeUnit.SECONDS);
        }
    }
}
