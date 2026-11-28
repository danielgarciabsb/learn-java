package org.aprenderjava.apis.arquivos;

import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import org.junit.jupiter.api.io.TempDir;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.apis.arquivos.ArquivosECodificacao.*;

/** Verifica os resultados do capítulo de I/O, NIO e codificação. */
class ArquivosECodificacaoTest {

    @TempDir
    Path temporario;

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        assertEquals("ação", gravarELer(temporario.resolve("texto.txt"), "ação"));
        assertArrayEquals(new byte[] {2, 3}, recortarBuffer());
        assertEquals(StandardCharsets.UTF_8, codificacaoPadrao());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        Path arquivo = temporario.resolve("linhas.txt");
        Files.writeString(arquivo, "\nJava\nJVM");
        assertEquals(Optional.of("Java"), primeiraLinhaUtil(arquivo));
        Files.writeString(arquivo, "");
        assertEquals(Optional.empty(), primeiraLinhaUtil(arquivo));
    }
}
