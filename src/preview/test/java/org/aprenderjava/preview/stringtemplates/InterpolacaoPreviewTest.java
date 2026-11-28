package org.aprenderjava.preview.stringtemplates;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.preview.stringtemplates.InterpolacaoPreview.*;

/** Verifica os resultados do capítulo de String Templates (Java 21 preview). */
class InterpolacaoPreviewTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Tema: Java (21)", rotulo("Java", 21));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("Java 21", calcularVersao());
    }
}
