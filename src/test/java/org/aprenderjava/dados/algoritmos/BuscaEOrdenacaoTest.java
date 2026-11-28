package org.aprenderjava.dados.algoritmos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.dados.algoritmos.BuscaEOrdenacao.*;

/** Verifica os resultados do capítulo de Busca e ordenação. */
class BuscaEOrdenacaoTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        int[] valores = {1, 3, 5};
        assertEquals(2, linear(valores, 5));
        assertEquals(2, binaria(valores, 5));
        assertEquals(-1, linear(valores, 4));
        assertEquals(-1, binaria(valores, 4));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        int[] origem = {4, 1, 4, -2};
        assertArrayEquals(new int[] {-2, 1, 4, 4}, mergeSort(origem));
        assertArrayEquals(new int[] {4, 1, 4, -2}, origem);
        assertArrayEquals(new int[0], mergeSort(new int[0]));
    }
}
