package org.aprenderjava.concorrencia.starvation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Verifica a dependência circular pelo worker e a composição que libera o pool. */
class StarvationTest {

    /** O único worker está ocupado enquanto a tarefa dependente fica na fila. */
    @Test
    void dependenteNaoProgrideEnquantoWorkerEstaOcupado() throws Exception {
        assertTrue(Starvation.verificarEsperaNoMesmoPool());
    }

    /** O mesmo pool completa as duas etapas quando nenhuma delas bloqueia o worker. */
    @Test
    void solucaoDoExercicio() throws Exception {
        assertEquals(21, Starvation.encadearSemBloquear());
    }
}
