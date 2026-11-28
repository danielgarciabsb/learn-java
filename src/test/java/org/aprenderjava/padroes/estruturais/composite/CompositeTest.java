package org.aprenderjava.padroes.estruturais.composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.estruturais.composite.Composite.*;

/** Verifica os resultados do capítulo de Composite. */
class CompositeTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(30, somarAulas());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(35, somarGrupos());
    }
}
