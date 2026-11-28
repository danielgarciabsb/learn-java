package org.aprenderjava.padroes.comportamentais.visitor;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.comportamentais.visitor.Visitor.*;

/** Verifica os resultados do capítulo de Visitor. */
class VisitorTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(16, somarDuracao());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of("Aula: Java", "Perguntas: 3"), listarDescricoes());
    }
}
