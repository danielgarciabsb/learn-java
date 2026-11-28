package org.aprenderjava.padroes.comportamentais.command;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.comportamentais.command.Command.*;

/** Verifica os resultados do capítulo de Command. */
class CommandTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Java", executarEdicao());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("Java", desfazerEdicao());
    }
}
