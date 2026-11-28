package org.aprenderjava.apis.regex;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.apis.regex.ExpressoesRegulares.*;

/** Verifica os resultados do capítulo de Expressões regulares. */
class ExpressoesRegularesTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of("21", "17"), extrairIds("JAVA-21 e JVM-17"));
        assertTrue(extrairIds("sem códigos").isEmpty());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertTrue(codigoValido("JAVA-21"));
        assertFalse(codigoValido("use JAVA-21"));
        assertFalse(codigoValido("java-21"));
    }
}
