package org.aprenderjava.objetos.contratos;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/** Modela chaves de valor, ordenação natural e cópia defensiva. */
public final class ContratosDeValor {

    private ContratosDeValor() {
    }

    /**
     * Verifica a consistência entre igualdade, hash e ordem.
     *
     * @return true se as buscas coerentes com a igualdade encontrarem a chave
     */
    public static boolean compararChaves() {
        Chave a = new Chave("A", 2);
        Chave b = new Chave("A", 2);
        Chave c = new Chave("A", 3);
        Set<Chave> porHash = new HashSet<>(List.of(a, c));
        Set<Chave> porOrdem = new TreeSet<>(List.of(a, c));
        return a.equals(b) && a.hashCode() == b.hashCode()
                && a.compareTo(b) == 0 && a.compareTo(c) < 0
                && porHash.contains(b) && porOrdem.contains(b);
    }

    /**
     * Captura uma lista imutável com cópia defensiva.
     *
     * @param temas temas de origem
     * @return instantâneo imutável
     */
    public static List<String> copiarTemas(List<String> temas) {
        return new Grade(temas).temas();
    }

    /** Chave ordenada primeiro por seção e depois por número. */
    private record Chave(String secao, int numero) implements Comparable<Chave> {
        @Override
        public int compareTo(Chave outra) {
            int porSecao = secao.compareTo(outra.secao);
            return porSecao != 0 ? porSecao : Integer.compare(numero, outra.numero);
        }
    }

    /** Captura uma lista que pode vir de uma coleção mutável. */
    private record Grade(List<String> temas) {
        Grade {
            temas = List.copyOf(temas);
        }
    }
}
