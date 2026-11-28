package org.aprenderjava.padroes.comportamentais.iterator;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.NoSuchElementException;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.comportamentais.iterator.IteratorPattern.*;

/** Verifica os resultados do capítulo de Iterator. */
class IteratorPatternTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of("Java", "JVM"), percorrer());
        assertThrows(NoSuchElementException.class, () -> new Temas().iterator().next());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of("Java", "JVM", "Java"), percorrerComCursoresIndependentes());
    }
}
