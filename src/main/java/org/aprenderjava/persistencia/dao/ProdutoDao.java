package org.aprenderjava.persistencia.dao;

import jakarta.persistence.EntityManager;
import java.util.List;
import org.aprenderjava.persistencia.entidades.Produto;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/** Implementa manualmente uma consulta de estoque com a API de persistência. */
@Repository
public class ProdutoDao {

    private final EntityManager entityManager;

    /**
     * Recebe o gerenciador de entidades que participa da transação Spring.
     *
     * @param entityManager acesso ao contexto de persistência atual
     */
    public ProdutoDao(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    /**
     * Encontra produtos com estoque estritamente inferior ao limite.
     *
     * @param limite quantidade a partir da qual o produto deixa de ser elegível
     * @return produtos ordenados por estoque e, em caso de empate, por identificador
     */
    @Transactional(readOnly = true)
    public List<Produto> listarAbaixoDe(int limite) {
        return entityManager.createQuery("""
                        select p from Produto p
                        where p.estoque < :limite
                        order by p.estoque, p.id
                        """, Produto.class)
                .setParameter("limite", limite)
                .getResultList();
    }
}
