package org.aprenderjava.concorrencia.completable;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/** Compõe etapas assíncronas e trata falhas sem bloquear no meio do pipeline. */
public final class ComposicaoAssincrona {

    private ComposicaoAssincrona() {
    }

    /**
     * Faz a soma de duas tarefas e transforma o resultado após compor outra etapa.
     *
     * @return rótulo construído pelas etapas
     * @throws InterruptedException se interromper a espera
     * @throws ExecutionException se uma etapa falhar
     * @throws TimeoutException se a espera ultrapassar o prazo
     */
    public static String combinar() throws InterruptedException, ExecutionException, TimeoutException {
        try (var executor = Executors.newFixedThreadPool(2)) {
            CompletableFuture<Integer> base = CompletableFuture.supplyAsync(() -> 8, executor);
            CompletableFuture<Integer> incremento = CompletableFuture.supplyAsync(() -> 13, executor);
            return base.thenCombine(incremento, Integer::sum)
                    .thenCompose(versao -> CompletableFuture.supplyAsync(() -> "Java " + versao, executor))
                    .thenApply(String::trim)
                    .get(3, TimeUnit.SECONDS);
        }
    }

    /**
     * Converte uma falha conhecida em resultado padrão e mantém as demais falhas.
     *
     * @param tarefa tarefa a observar
     * @return futuro com o valor original ou o fallback indicado
     */
    public static CompletableFuture<String> comFallback(CompletableFuture<String> tarefa) {
        return tarefa.exceptionally(erro -> {
            Throwable causa = erro instanceof CompletionException ? erro.getCause() : erro;
            if (causa instanceof IllegalArgumentException) {
                return "resultado padrão";
            }
            throw erro instanceof CompletionException encapsulado ? encapsulado : new CompletionException(erro);
        });
    }
}
