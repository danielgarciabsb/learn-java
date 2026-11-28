package org.aprenderjava.padroes.estruturais.bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.estruturais.bridge.Bridge.*;

/** Verifica os resultados do capítulo de Bridge. */
class BridgeTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Java", renderizarSimples());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("[Destaque: Java]", renderizarDestacado());
    }
}
