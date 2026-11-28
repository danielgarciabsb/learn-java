package org.aprenderjava.padroes.comportamentais.memento;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.comportamentais.memento.Memento.*;

/** Verifica os resultados do capítulo de Memento. */
class MementoTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Java", restaurar());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of("Java 21", "Java"), percorrerHistorico());
    }
}
