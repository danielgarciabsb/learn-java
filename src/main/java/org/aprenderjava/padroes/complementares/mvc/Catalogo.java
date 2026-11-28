package org.aprenderjava.padroes.complementares.mvc;

import java.util.List;

/** Modelo do capítulo de MVC, com dados em memória e regras de seleção. */
public final class Catalogo {

    /**
     * Define um assunto que pode ser apresentado no catálogo.
     *
     * @param nome texto exibido na lista
     * @param categoria categoria usada na filtragem
     */
    public record Assunto(String nome, String categoria) {
    }

    private static final List<Assunto> ASSUNTOS = List.of(
            new Assunto("Threads virtuais", "java"),
            new Assunto("Coleções sequenciadas", "java"),
            new Assunto("Builder", "padroes"),
            new Assunto("Strategy", "padroes"));

    private Catalogo() {
    }

    /**
     * Busca todos os assuntos ou somente os de uma categoria conhecida.
     *
     * @param categoria java, padroes ou null para listar tudo
     * @return assuntos em ordem de apresentação
     * @throws IllegalArgumentException se a categoria não for reconhecida
     */
    public static List<Assunto> listar(String categoria) {
        if (categoria == null) {
            return ASSUNTOS;
        }
        return switch (categoria) {
            case "java", "padroes" -> ASSUNTOS.stream()
                    .filter(assunto -> assunto.categoria().equals(categoria))
                    .toList();
            default -> throw new IllegalArgumentException("Categoria inválida");
        };
    }
}
