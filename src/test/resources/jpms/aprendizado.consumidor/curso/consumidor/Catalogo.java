package curso.consumidor;

import curso.api.Rotulos;

/** Consumidor da API publicada pela biblioteca. */
public final class Catalogo {
    private Catalogo() {
    }

    /**
     * Formata o tema principal do catálogo.
     *
     * @return rótulo completo
     */
    public static String tema() {
        return Rotulos.tema("Java");
    }
}
