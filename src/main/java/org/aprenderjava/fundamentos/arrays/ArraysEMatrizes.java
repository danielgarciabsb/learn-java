package org.aprenderjava.fundamentos.arrays;

import java.util.Arrays;

/** Percorre arrays, copia elementos e calcula a soma de uma matriz irregular. */
public final class ArraysEMatrizes {

    private ArraysEMatrizes() {
    }

    /**
     * Mostra os primeiros elementos do vetor original e da cópia alterada.
     *
     * @return primeiro elemento do original e da cópia, nessa ordem
     */
    public static int[] copiarVetor() {
        int[] original = {1, 2, 3};
        int[] copia = Arrays.copyOf(original, original.length);
        copia[0] = 7;
        return new int[] {original[0], copia[0]};
    }

    /**
     * Soma as células percorrendo uma linha por vez.
     *
     * @param matriz linhas a somar
     * @return soma das células
     */
    public static int somar(int[][] matriz) {
        int total = 0;
        for (int[] linha : matriz) {
            for (int valor : linha) {
                total += valor;
            }
        }
        return total;
    }

    /**
     * Cria uma cópia independente de cada linha.
     *
     * @param matriz matriz original
     * @return matriz copiada
     */
    public static int[][] copiarMatriz(int[][] matriz) {
        int[][] copia = new int[matriz.length][];
        for (int i = 0; i < matriz.length; i++) {
            copia[i] = matriz[i].clone();
        }
        return copia;
    }
}
