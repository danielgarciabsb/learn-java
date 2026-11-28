package org.aprenderjava.preview.scopedvalues;

import java.util.List;

/** Disponibiliza contexto dentro de uma vinculação delimitada. */
public final class ValoresDeEscopo {

    private ValoresDeEscopo() {
    }

    private static final ScopedValue<String> TEMA = ScopedValue.newInstance();

    /**
     * Obtém um valor dentro do escopo delimitado.
     *
     * @param tema conteúdo a vincular
     * @return valor visível dentro do escopo
     * @throws Exception se a operação no escopo falhar
     */
    public static String lerDentro(String tema) throws Exception {
        return ScopedValue.where(TEMA, tema).call(TEMA::get);
    }

    /**
     * Confere se a chave está vinculada.
     *
     * @return true se a chave possuir uma vinculação ativa
     */
    public static boolean estaVinculado() {
        return TEMA.isBound();
    }

    /**
     * Observa a restauração do valor após um escopo interno.
     *
     * @return leituras em ordem cronológica
     * @throws Exception se uma operação no escopo falhar
     */
    public static List<String> sombrear() throws Exception {
        return ScopedValue.where(TEMA, "Java").call(() -> {
            String antes = TEMA.get();
            String durante = ScopedValue.where(TEMA, "JVM").call(TEMA::get);
            return List.of(antes, durante, TEMA.get());
        });
    }
}
