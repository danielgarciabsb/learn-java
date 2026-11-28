package org.aprenderjava.persistencia.hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.OptimisticLockException;
import jakarta.persistence.PersistenceContext;
import org.aprenderjava.persistencia.entidades.Produto;
import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.aprenderjava.persistencia.DadosDeTeste.persistirProduto;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Verifica identidade, dirty checking e controle de versão com Hibernate e H2. */
@DataJpaTest(showSql = false)
class ContextoDePersistenciaTest {

    @PersistenceContext
    private EntityManager entityManager;

    /** As APIs JPA e Hibernate compartilham a identidade no mesmo contexto. */
    @Test
    void encontraMesmaInstanciaNasDuasApis() {
        long id = persistirProduto(entityManager, "Caderno", 5, "Papelaria").getId();
        entityManager.clear();

        assertTrue(ContextoDePersistencia.compartilharIdentidade(entityManager, id));
    }

    /** O flush aplica as mudanças gerenciadas e o clear desanexa as instâncias. */
    @Test
    void sincronizaMudancasDaEntidadeGerenciada() {
        Produto gerenciado = persistirProduto(entityManager, "Caderno", 5, "Papelaria");
        long id = gerenciado.getId();
        long versaoInicial = gerenciado.getVersao();
        gerenciado.baixarEstoque(2);
        entityManager.flush();
        entityManager.clear();

        assertFalse(entityManager.contains(gerenciado));
        gerenciado.baixarEstoque(1);
        entityManager.flush();
        Produto recarregado = entityManager.find(Produto.class, id);

        assertEquals(3, recarregado.getEstoque());
        assertEquals(versaoInicial + 1, recarregado.getVersao());
    }

    /** Uma cópia desanexada com versão antiga é rejeitada mesmo sem threads concorrentes no teste. */
    @Test
    void rejeitaVersaoAntigaAoMesclar() {
        Produto desanexado = persistirProduto(entityManager, "Caderno", 5, "Papelaria");
        entityManager.detach(desanexado);
        Produto atual = entityManager.find(Produto.class, desanexado.getId());
        atual.baixarEstoque(1);
        entityManager.flush();
        desanexado.baixarEstoque(2);

        assertThrows(OptimisticLockException.class, () -> {
            entityManager.merge(desanexado);
            entityManager.flush();
        });
    }
}
