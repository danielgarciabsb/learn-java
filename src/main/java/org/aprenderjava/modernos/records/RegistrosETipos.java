package org.aprenderjava.modernos.records;

import java.util.Optional;

/** Modela valores transparentes e extrai uma referência tipada com instanceof. */
public final class RegistrosETipos {

    private RegistrosETipos() {
    }

    /**
     * Usa instanceof para extrair Aula e formatar seus valores.
     *
     * @param item valor cujo tipo ainda é desconhecido
     * @return rótulo para aulas e vazio para os outros tipos
     */
    public static Optional<String> rotulo(Object item) {
        if (item instanceof Aula aula) {
            return Optional.of(aula.tema() + " (" + aula.minutos() + " min)");
        }
        return Optional.empty();
    }

    /**
     * Dados de uma aula de duração positiva.
     *
     * @param tema nome da aula
     * @param minutos duração da aula
     */
    public record Aula(String tema, int minutos) {
        /** Impede a criação de aulas sem duração positiva. */
        public Aula {
            if (minutos <= 0) {
                throw new IllegalArgumentException("A duração deve ser positiva");
            }
        }
    }
}
