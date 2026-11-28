package org.aprenderjava.dados.arvores;

import java.util.ArrayList;
import java.util.List;

/** Insere valores e percorre uma árvore binária de busca. */
public final class ArvoreBinaria {

    private ArvoreBinaria() {
    }

    /**
     * Devolve os valores no percurso em ordem.
     *
     * @return valores da árvore em ordem crescente
     */
    public static List<Integer> ordenarNaArvore() {
        No raiz = construir();
        List<Integer> ordem = new ArrayList<>();
        percorrer(raiz, ordem);
        return ordem;
    }

    /**
     * Consulta presença numa árvore de demonstração.
     *
     * @param procurado valor buscado
     * @return se o valor está presente
     */
    public static boolean contem(int procurado) {
        No atual = construir();
        while (atual != null) {
            if (procurado == atual.valor) {
                return true;
            }
            atual = procurado < atual.valor ? atual.esquerda : atual.direita;
        }
        return false;
    }

    /** Nó com duas referências filhas, ausentes nas folhas. */
    private static final class No {
        private final int valor;
        private No esquerda;
        private No direita;

        No(int valor) {
            this.valor = valor;
        }
    }

    /** Insere os exemplos em uma ordem que forma subárvores dos dois lados. */
    private static No construir() {
        No raiz = new No(3);
        for (int valor : new int[] {1, 4, 2}) {
            inserir(raiz, valor);
        }
        return raiz;
    }

    /** Insere uma chave ao preservar a divisão em valores menores e maiores. */
    private static No inserir(No raiz, int valor) {
        if (raiz == null) {
            return new No(valor);
        }
        if (valor < raiz.valor) {
            raiz.esquerda = inserir(raiz.esquerda, valor);
        } else if (valor > raiz.valor) {
            raiz.direita = inserir(raiz.direita, valor);
        }
        return raiz;
    }

    /** Colhe chaves por ordem crescente sem ordenar uma lista intermediária. */
    private static void percorrer(No raiz, List<Integer> ordem) {
        if (raiz != null) {
            percorrer(raiz.esquerda, ordem);
            ordem.add(raiz.valor);
            percorrer(raiz.direita, ordem);
        }
    }
}
