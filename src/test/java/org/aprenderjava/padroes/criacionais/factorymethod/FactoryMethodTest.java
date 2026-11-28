package org.aprenderjava.padroes.criacionais.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.criacionais.factorymethod.FactoryMethod.*;

/** Verifica os resultados do capítulo de Factory Method. */
class FactoryMethodTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("enviado: e-mail ok", notificarPorEmail());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("enviado: SMS ok", notificarPorSms());
    }
}
