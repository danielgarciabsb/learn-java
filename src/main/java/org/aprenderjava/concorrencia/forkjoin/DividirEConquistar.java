package org.aprenderjava.concorrencia.forkjoin;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

/** Divide uma tarefa recursivamente e combina resultados em um pool próprio. */
public final class DividirEConquistar {

    private DividirEConquistar() {
    }

    /**
     * Calcula a soma de uma cópia da entrada com uma tarefa Fork/Join.
     *
     * @param valores números a somar
     * @return soma dos valores
     */
    public static long somar(long[] valores) {
        long[] copia = valores.clone();
        try (var pool = new ForkJoinPool(2)) {
            return pool.invoke(new Soma(copia, 0, copia.length));
        }
    }

    /** Soma um intervalo cujo fim é exclusivo, repartindo intervalos grandes. */
    private static final class Soma extends RecursiveTask<Long> {
        private final long[] valores;
        private final int inicio;
        private final int fim;

        Soma(long[] valores, int inicio, int fim) {
            this.valores = valores;
            this.inicio = inicio;
            this.fim = fim;
        }

        @Override
        protected Long compute() {
            if (fim - inicio <= 2) {
                long soma = 0;
                for (int i = inicio; i < fim; i++) {
                    soma += valores[i];
                }
                return soma;
            }
            int meio = inicio + (fim - inicio) / 2;
            Soma esquerda = new Soma(valores, inicio, meio);
            esquerda.fork();
            long direita = new Soma(valores, meio, fim).compute();
            return esquerda.join() + direita;
        }
    }
}
