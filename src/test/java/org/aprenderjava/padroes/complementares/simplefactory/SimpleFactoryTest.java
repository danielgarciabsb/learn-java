package org.aprenderjava.padroes.complementares.simplefactory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.complementares.simplefactory.SimpleFactory.*;

/** Verifica os resultados do capítulo de Simple Factory. */
class SimpleFactoryTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("[Java]", formatarComColchetes());
        assertEquals("Java", criar("simples").formatar("Java"));
        assertThrows(IllegalArgumentException.class, () -> criar("csv"));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("Tema: Java", formatarTitulo());
    }
}
