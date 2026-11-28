package org.aprenderjava.apis.reflexao;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/** Inspeciona um tipo e lê metadados em tempo de execução. */
public final class Metadados {

    private Metadados() {
    }

    /**
     * Lê os metadados da classe de exemplo.
     *
     * @return nome da classe e valor da anotação
     */
    public static List<String> inspecionarTipo() {
        Class<Curso> tipo = Curso.class;
        return List.of(tipo.getSimpleName(), tipo.getAnnotation(Tema.class).value());
    }

    /**
     * Enumera e ordena somente os métodos anotados.
     *
     * @return nomes dos métodos em ordem alfabética
     */
    public static List<String> metodosAnotados() {
        return Arrays.stream(Curso.class.getDeclaredMethods())
                .filter(metodo -> metodo.isAnnotationPresent(Tema.class))
                .map(Method::getName)
                .sorted()
                .toList();
    }

    /** Descreve um assunto em uma classe ou um método. */
    @Target({ElementType.TYPE, ElementType.METHOD})
    @Retention(RetentionPolicy.RUNTIME)
    private @interface Tema {
        String value();
    }

    /** Tipo que expõe metadados para o exemplo de inspeção. */
    @Tema("Java")
    private static final class Curso {
        @Tema("linguagem")
        void sintaxe() {
        }

        @Tema("JVM")
        void bytecode() {
        }

        void interno() {
        }
    }
}
