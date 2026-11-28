package org.aprenderjava.funcional.optional;

import org.junit.jupiter.api.Test;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.funcional.optional.ValoresOpcionais.*;

/** Verifica os resultados do capítulo de Optional. */
class ValoresOpcionaisTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(Optional.of("JAVA"), rotulo(" Java "));
        assertEquals(Optional.empty(), rotulo(null));
        assertEquals(Optional.empty(), rotulo(" "));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("JAVA", rotuloOuPadrao("Java", () -> fail("não deve calcular fallback")));
        assertEquals("GERAL", rotuloOuPadrao(null, () -> "GERAL"));
    }
}
