package org.aprenderjava.jvm.jpms;

import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import javax.tools.ToolProvider;
import org.junit.jupiter.api.io.TempDir;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.jvm.jpms.ModulosJpms.*;

/** Verifica os resultados do capítulo de JPMS, requires e exports. */
class ModulosJpmsTest {

    @TempDir
    Path temporario;

    /** Compila os descritores e as classes reais do exemplo com o javac do JDK ativo. */
    private ModuleLayer compilarECriarCamada() throws Exception {
        Path fontes = Path.of(ModulosJpmsTest.class.getResource("/jpms").toURI());
        Path modulos = Files.createDirectory(temporario.resolve("modulos"));
        var argumentos = new ArrayList<>(java.util.List.of("--release", "9",
                "--module-source-path", fontes.toString(), "-d", modulos.toString()));
        try (var arquivos = Files.walk(fontes)) {
            arquivos.filter(arquivo -> arquivo.toString().endsWith(".java"))
                    .sorted().map(Path::toString).forEach(argumentos::add);
        }
        int codigo = ToolProvider.getSystemJavaCompiler().run(null, null, null,
                argumentos.toArray(String[]::new));
        assertEquals(0, codigo, "falha na compilação dos módulos didáticos");
        return carregar(modulos);
    }

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        var camada = compilarECriarCamada();
        assertEquals("Tema: Java", executar(camada));
        assertTrue(camada.findModule("aprendizado.biblioteca").isPresent());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        var camada = compilarECriarCamada();
        assertTrue(exportadoAoConsumidor(camada, "curso.api"));
        assertFalse(exportadoAoConsumidor(camada, "curso.interno"));
    }
}
