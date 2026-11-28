package org.aprenderjava.concorrencia.livelock;

import org.aprenderjava.concorrencia.deadlock.Deadlock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Verifica as tentativas sem progresso e a solução com ordem global de locks. */
class LivelockTest {

    /** As duas threads repetem as tentativas, mas nenhuma adquire os dois locks. */
    @Test
    void novasTentativasNaoGeramProgresso() throws Exception {
        assertEquals(0, Livelock.tentarEmSincronia());
    }

    /** A ordem de aquisição compartilhada permite que ambas as operações terminem. */
    @Test
    void solucaoDoExercicio() throws Exception {
        assertEquals(2, Deadlock.executarEmOrdem());
    }
}
