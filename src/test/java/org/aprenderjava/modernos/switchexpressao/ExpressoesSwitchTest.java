package org.aprenderjava.modernos.switchexpressao;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.modernos.switchexpressao.ExpressoesSwitch.*;

/** Verifica os resultados do capítulo de Expressões switch e yield. */
class ExpressoesSwitchTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Java", rotulo(false));
        assertEquals("Linguagem Java", rotulo(true));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("Tema: Java", descrever(" Java ", "descritivo"));
        assertEquals("Java", descrever("Java", "simples"));
    }
}
