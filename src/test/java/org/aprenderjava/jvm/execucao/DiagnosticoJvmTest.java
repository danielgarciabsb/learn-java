package org.aprenderjava.jvm.execucao;

import org.junit.jupiter.api.Test;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.io.TempDir;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.jvm.execucao.DiagnosticoJvm.*;

/** Verifica os resultados do capítulo de JVM, class loading, memória e JFR. */
class DiagnosticoJvmTest {

    @TempDir
    Path temporario;

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        assertTrue(observarRuntime());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        assertEquals(List.of("revisão"), gravarEvento(temporario.resolve("estudo.jfr")));
    }
}
