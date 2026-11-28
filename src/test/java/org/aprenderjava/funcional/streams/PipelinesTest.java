package org.aprenderjava.funcional.streams;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.funcional.streams.Pipelines.*;

/** Verifica os resultados do capítulo de Streams, collectors e paralelismo. */
class PipelinesTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(Map.of(4, 2L, 3, 1L), agruparPorTamanho(List.of("java", "code", "jvm")));
        assertEquals(30, somarQuadrados());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of("java", "jvm"), normalizar(List.of(" Java ", "java", " ", "JVM")));
    }
}
