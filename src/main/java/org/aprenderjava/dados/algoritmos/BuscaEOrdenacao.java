package org.aprenderjava.dados.algoritmos;

/** Contrasta busca linear, busca binária e merge sort. */
public final class BuscaEOrdenacao {

    private BuscaEOrdenacao() {
    }

    /**
     * Percorre os itens até encontrar o alvo.
     *
     * @param valores dados a percorrer
     * @param alvo valor procurado
     * @return índice encontrado ou -1
     */
    public static int linear(int[] valores, int alvo) {
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] == alvo) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Reduz o intervalo pela metade a cada comparação.
     *
     * @param ordenados valores em ordem crescente
     * @param alvo valor procurado
     * @return um índice encontrado ou -1
     */
    public static int binaria(int[] ordenados, int alvo) {
        int inicio = 0;
        int fim = ordenados.length - 1;
        while (inicio <= fim) {
            int meio = inicio + (fim - inicio) / 2;
            if (ordenados[meio] == alvo) {
                return meio;
            }
            if (ordenados[meio] < alvo) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
        return -1;
    }

    /**
     * Ordena uma cópia e reutiliza um único array auxiliar.
     *
     * @param valores dados a ordenar
     * @return cópia ordenada
     */
    public static int[] mergeSort(int[] valores) {
        int[] ordenados = valores.clone();
        ordenar(ordenados, new int[ordenados.length], 0, ordenados.length);
        return ordenados;
    }

    /** Ordena o intervalo iniciado em inicio e terminado antes de fim. */
    private static void ordenar(int[] valores, int[] auxiliar, int inicio, int fim) {
        if (fim - inicio < 2) {
            return;
        }
        int meio = inicio + (fim - inicio) / 2;
        ordenar(valores, auxiliar, inicio, meio);
        ordenar(valores, auxiliar, meio, fim);
        System.arraycopy(valores, inicio, auxiliar, inicio, fim - inicio);
        int esquerda = inicio;
        int direita = meio;
        for (int posicao = inicio; posicao < fim; posicao++) {
            if (esquerda < meio && (direita >= fim || auxiliar[esquerda] <= auxiliar[direita])) {
                valores[posicao] = auxiliar[esquerda++];
            } else {
                valores[posicao] = auxiliar[direita++];
            }
        }
    }
}
