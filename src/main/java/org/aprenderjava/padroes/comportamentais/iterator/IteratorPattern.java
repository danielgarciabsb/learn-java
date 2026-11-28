package org.aprenderjava.padroes.comportamentais.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/** Percorre uma coleção sem revelar sua forma de armazenamento. */
public final class IteratorPattern {

    private IteratorPattern() {
    }

    /**
     * Lê a sequência pelo contrato Iterable.
     *
     * @return itens na ordem de iteração
     */
    public static List<String> percorrer() {
        List<String> valores = new ArrayList<>();
        for (String item : new Temas("Java", "JVM")) {
            valores.add(item);
        }
        return valores;
    }

    /**
     * Intercala dois iteradores com cursores separados.
     *
     * @return valores retornados pelas três chamadas a next
     */
    public static List<String> percorrerComCursoresIndependentes() {
        Temas temas = new Temas("Java", "JVM");
        var primeiro = temas.iterator();
        var segundo = temas.iterator();
        return List.of(primeiro.next(), primeiro.next(), segundo.next());
    }

    /** Agregado que expõe somente o contrato de percurso. */
    record Temas(String... armazenamento) implements Iterable<String> {
        Temas {
            armazenamento = armazenamento.clone();
        }

        @Override
        public String[] armazenamento() {
            return armazenamento.clone();
        }

        @Override
        public Iterator<String> iterator() {
            return new Iterator<>() {
                private int indice;

                public boolean hasNext() {
                    return indice < armazenamento.length;
                }

                public String next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException("Fim da lista");
                    }
                    return armazenamento[indice++];
                }
            };
        }
    }
}
