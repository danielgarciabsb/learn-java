package org.aprenderjava.modernos.textblocks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.modernos.textblocks.BlocosDeTexto.*;

/** Verifica os resultados do capítulo de Text blocks. */
class BlocosDeTextoTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Java\n  JVM\n", manterIndentacao());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("Tema: Java\nExercício\n", cartaz("Java"));
    }
}
