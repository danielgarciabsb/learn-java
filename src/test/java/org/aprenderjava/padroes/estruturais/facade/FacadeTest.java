package org.aprenderjava.padroes.estruturais.facade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.estruturais.facade.Facade.*;

/** Verifica os resultados do capítulo de Facade. */
class FacadeTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("valor 30, entrega agendada", fazerPedido());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("item indisponível", pedirItemAusente());
        var balcao = new Balcao(item -> false, item -> fail("não deve calcular a cobrança"),
                item -> fail("não deve agendar a entrega"));
        assertEquals("item indisponível", balcao.pedir("caderno"));
    }
}
