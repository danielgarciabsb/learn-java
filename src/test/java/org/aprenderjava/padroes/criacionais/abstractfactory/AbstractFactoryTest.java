package org.aprenderjava.padroes.criacionais.abstractfactory;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.criacionais.abstractfactory.AbstractFactory.*;

/** Verifica os resultados do capítulo de Abstract Factory. */
class AbstractFactoryTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of("botão claro", "menu claro"), montarTelaClara());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of("botão escuro", "menu escuro"), montarTelaEscura());
    }
}
