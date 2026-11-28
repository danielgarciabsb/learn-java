package org.aprenderjava.padroes.criacionais.singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.criacionais.singleton.Singleton.*;

/** Verifica os resultados do capítulo de Singleton. */
class SingletonTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertTrue(compartilharInstancia());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("Catálogo de Java", tituloDoCatalogo());
    }
}
