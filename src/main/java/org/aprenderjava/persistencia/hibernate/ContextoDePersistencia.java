package org.aprenderjava.persistencia.hibernate;

import jakarta.persistence.EntityManager;
import org.aprenderjava.persistencia.entidades.Produto;
import org.hibernate.Session;

/** Mostra a relação entre o contexto JPA e a sessão do provedor Hibernate. */
public final class ContextoDePersistencia {

    private ContextoDePersistencia() {
    }

    /**
     * Busca um produto pelos dois contratos dentro do mesmo contexto ativo.
     *
     * @param entityManager API JPA de um contexto de persistência ativo
     * @param id identificador do produto a consultar
     * @return se as duas buscas devolveram a mesma instância de um produto existente
     */
    public static boolean compartilharIdentidade(EntityManager entityManager, long id) {
        Produto peloJpa = entityManager.find(Produto.class, id);
        Session sessao = entityManager.unwrap(Session.class);
        Produto peloHibernate = sessao.find(Produto.class, id);
        return peloJpa != null && peloJpa == peloHibernate;
    }
}
