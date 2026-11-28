package org.aprenderjava.preview.maininstancia;

import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.io.TempDir;


import static org.junit.jupiter.api.Assertions.*;

/** Verifica os resultados do capítulo de Classes sem nome e main de instância (Java 21 preview). */
class MainDeInstanciaTest {

    @TempDir
    Path temporario;

    /** Executa o mesmo lançador que está rodando o teste e aplica um prazo. */
    private String executar(String... argumentos) throws Exception {
        String binario = System.getProperty("os.name").startsWith("Windows") ? "java.exe" : "java";
        var comando = new ArrayList<>(List.of(Path.of(System.getProperty("java.home"), "bin", binario).toString(),
                "--enable-preview"));
        comando.addAll(List.of(argumentos));
        Path saida = temporario.resolve("saida.log");
        Path diagnostico = temporario.resolve("diagnostico.log");
        Process processo = new ProcessBuilder(comando)
                .redirectOutput(saida.toFile())
                .redirectError(diagnostico.toFile())
                .start();
        try {
            assertTrue(processo.waitFor(10, TimeUnit.SECONDS), "lançador excedeu o prazo");
            assertEquals(0, processo.exitValue(), Files.readString(diagnostico));
            return Files.readString(saida).strip();
        } finally {
            if (processo.isAlive()) {
                processo.destroyForcibly();
                assertTrue(processo.waitFor(3, TimeUnit.SECONDS));
            }
        }
    }

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        Path fonte = Path.of(MainDeInstanciaTest.class.getResource("/maininstancia/Ola.java").toURI());
        assertEquals("Java 21", executar("--source", "21", fonte.toString()));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        Path classes = Path.of(MainDeInstancia.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        assertEquals("Classe nomeada: Java", executar("-cp", classes.toString(), MainDeInstancia.class.getName()));
    }
}
