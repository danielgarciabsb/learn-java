package org.aprenderjava.padroes.comportamentais.chainofresponsibility;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.comportamentais.chainofresponsibility.ChainOfResponsibility.*;

/** Verifica os resultados do capítulo de Chain of Responsibility. */
class ChainOfResponsibilityTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("técnico", resolverAcesso());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("financeiro", resolverFatura());
        assertEquals("sem atendimento", cadeia().atender("envio"));
    }
}
