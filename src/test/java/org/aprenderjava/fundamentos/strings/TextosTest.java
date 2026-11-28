package org.aprenderjava.fundamentos.strings;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.fundamentos.strings.Textos.*;

/** Verifica os resultados do capítulo de String, Unicode e StringBuilder. */
class TextosTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of(3, 2), medirTexto());
        assertEquals("Java 21", montarTexto());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("😀", primeiroPontoDeCodigo("😀Java"));
        assertEquals("", primeiroPontoDeCodigo(""));
    }
}
