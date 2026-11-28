package org.aprenderjava.modernos.patternmatching;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.modernos.patternmatching.PadroesEstruturais.*;

/** Verifica os resultados do capítulo de Record patterns e switch com padrões. */
class PadroesEstruturaisTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Java (20 min)", descrever(new Aula("Java", 20)));
        assertEquals("grupo vazio", descrever(new Grupo(new Aula("JVM", 0))));
        assertEquals("sem item", descrever(null));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("grupo: JVM (15 min)", descrever(new Grupo(new Aula("JVM", 15))));
    }
}
