package org.aprenderjava.dados.collections;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.dados.collections.Colecoes.*;

/** Verifica os resultados do capítulo de List, Set, Map, Queue, Deque e heap. */
class ColecoesTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of("aba", "ab", "a", "b", "1"), compararEstruturas());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        var contagem = frequencias(List.of("java", "testes", "java"));
        assertEquals(Map.of("java", 2, "testes", 1), contagem);
        assertEquals(List.of("java", "testes"), new ArrayList<>(contagem.keySet()));
    }
}
