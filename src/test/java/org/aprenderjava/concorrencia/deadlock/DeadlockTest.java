package org.aprenderjava.concorrencia.deadlock;

import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.io.TempDir;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.concorrencia.deadlock.Deadlock.*;

/** Verifica os resultados do capítulo de Locks, deadlock e prevenção. */
class DeadlockTest {

    @TempDir
    Path temporario;

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        String executavel = System.getProperty("os.name").startsWith("Windows") ? "java.exe" : "java";
        Path java = Path.of(System.getProperty("java.home"), "bin", executavel);
        Path classes = Path.of(Deadlock.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        Path log = temporario.resolve("deadlock.log");
        Process filho = new ProcessBuilder(java.toString(), "-cp", classes.toString(), Deadlock.class.getName())
                .redirectErrorStream(true)
                .redirectOutput(log.toFile())
                .start();
        try {
            assertTrue(filho.waitFor(10, TimeUnit.SECONDS), "a JVM filha excedeu o prazo");
            String saida = Files.readString(log);
            assertEquals(0, filho.exitValue(), saida);
            assertTrue(saida.contains("deadlock detectado nas duas threads"), saida);
        } finally {
            if (filho.isAlive()) {
                filho.destroyForcibly();
                assertTrue(filho.waitFor(3, TimeUnit.SECONDS), "a JVM filha não encerrou");
            }
        }
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        assertEquals(2, executarEmOrdem());
    }
}
