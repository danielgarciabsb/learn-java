package org.aprenderjava.fundamentos.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.fundamentos.arrays.ArraysEMatrizes.*;

/** Verifica os resultados do capítulo de Arrays e matrizes. */
class ArraysEMatrizesTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertArrayEquals(new int[] {1, 7}, copiarVetor());
        assertEquals(6, somar(new int[][] {{1, 2}, {3}}));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        int[][] original = {{1, 2}, {3}};
        int[][] copia = copiarMatriz(original);
        copia[0][0] = 9;
        assertArrayEquals(new int[] {1, 2}, original[0]);
        assertArrayEquals(new int[] {3}, copia[1]);
    }
}
