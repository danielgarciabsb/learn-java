package org.aprenderjava.dados.grafos;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.dados.grafos.PercursosEmGrafos.*;

/** Verifica os resultados do capítulo de Grafos, BFS e DFS. */
class PercursosEmGrafosTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of("A", "B", "C", "D"), emLargura());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of("A", "B", "D", "C"), emProfundidade());
    }
}
