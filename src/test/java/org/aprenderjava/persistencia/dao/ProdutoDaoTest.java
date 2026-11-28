package org.aprenderjava.persistencia.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import org.aprenderjava.persistencia.entidades.Produto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

import static org.aprenderjava.persistencia.DadosDeTeste.persistirProduto;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Confirma que a consulta JPQL do DAO funciona contra um banco de dados real. */
@DataJpaTest(showSql = false)
@Import(ProdutoDao.class)
class ProdutoDaoTest {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private ProdutoDao dao;

    /** O parâmetro filtra abaixo do limite e a ordenação resolve empates pelo id. */
    @Test
    void listaApenasEstoqueAbaixoDoLimite() {
        persistirProduto(entityManager, "Caneta", 2, "Papelaria");
        persistirProduto(entityManager, "Régua", 3, "Papelaria");
        persistirProduto(entityManager, "Cola", 1, "Papelaria");
        persistirProduto(entityManager, "Lápis", 2, "Papelaria");
        entityManager.flush();
        entityManager.clear();

        assertEquals(List.of("Cola", "Caneta", "Lápis"),
                dao.listarAbaixoDe(3).stream().map(Produto::getNome).toList());
        assertTrue(dao.listarAbaixoDe(1).isEmpty());
    }
}
