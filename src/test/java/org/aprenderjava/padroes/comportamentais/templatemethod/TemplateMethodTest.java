package org.aprenderjava.padroes.comportamentais.templatemethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.comportamentais.templatemethod.TemplateMethod.*;

/** Verifica os resultados do capítulo de Template Method. */
class TemplateMethodTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Temas\nJava", gerarTexto());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("Temas\n[Java]", gerarComColchetes());
    }
}
