package org.aprenderjava.padroes.estruturais.decorator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.estruturais.decorator.Decorator.*;

/** Verifica os resultados do capítulo de Decorator. */
class DecoratorTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Tema: Java", adicionarPrefixo());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("[Tema: Java]", combinarDecoradores());
    }
}
