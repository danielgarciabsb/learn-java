package org.aprenderjava.persistencia;

import jakarta.persistence.EntityManager;
import org.aprenderjava.persistencia.entidades.Categoria;
import org.aprenderjava.persistencia.entidades.Produto;

/** Cria dados de exemplo dentro da transação de um teste. */
public final class DadosDeTeste {

    private DadosDeTeste() {
    }

    /**
     * Persiste uma categoria e um produto para consultar no teste.
     *
     * @param entityManager contexto de persistência do teste
     * @param nome nome do produto
     * @param estoque quantidade disponível
     * @param categoria nome da categoria a criar
     * @return produto gerenciado com identificador gerado pelo banco
     */
    public static Produto persistirProduto(EntityManager entityManager, String nome, int estoque, String categoria) {
        var grupo = new Categoria(categoria);
        entityManager.persist(grupo);
        var produto = new Produto(nome, estoque, grupo);
        entityManager.persist(produto);
        return produto;
    }
}
