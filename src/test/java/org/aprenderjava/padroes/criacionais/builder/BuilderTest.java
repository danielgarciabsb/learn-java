package org.aprenderjava.padroes.criacionais.builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.criacionais.builder.Builder.*;

/** Verifica os resultados do capítulo de Builder. */
class BuilderTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(new Consulta("cursos", 10), consultaPadrao());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(new Consulta("cursos", 25), consultaPersonalizada());
        assertThrows(IllegalArgumentException.class, () -> new Montador("cursos").limite(0).construir());
    }
}
