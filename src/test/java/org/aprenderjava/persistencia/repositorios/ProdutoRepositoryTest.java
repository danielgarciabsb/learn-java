package org.aprenderjava.persistencia.repositorios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import org.aprenderjava.persistencia.entidades.Categoria;
import org.aprenderjava.persistencia.entidades.Produto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.aprenderjava.persistencia.DadosDeTeste.persistirProduto;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Exercita o proxy de repositório e o plano de carregamento das categorias. */
@DataJpaTest(showSql = false)
class ProdutoRepositoryTest {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private ProdutoRepository produtos;

    /** Salva, busca pelo método derivado e exclui usando operações herdadas. */
    @Test
    void salvaConsultaEExclui() {
        var categoria = new Categoria("Papelaria");
        entityManager.persist(categoria);
        Produto caneta = produtos.save(new Produto("Caneta", 5, categoria));
        produtos.save(new Produto("Caderno", 2, categoria));
        entityManager.flush();
        entityManager.clear();

        assertEquals(List.of(caneta.getId()),
                produtos.findByNomeContainingIgnoreCaseOrderByNomeAscIdAsc("NET")
                        .stream().map(Produto::getId).toList());

        produtos.deleteById(caneta.getId());
        entityManager.flush();
        entityManager.clear();
        assertFalse(produtos.existsById(caneta.getId()));
    }

    /** A busca padrão deixa a associação lazy e a consulta com fetch join a inicializa. */
    @Test
    void carregaCategoriasNaConsultaDeCatalogo() {
        long id = persistirProduto(entityManager, "Caneta", 5, "Papelaria").getId();
        persistirProduto(entityManager, "Café", 2, "Alimentos");
        entityManager.flush();
        entityManager.clear();
        var estado = entityManager.getEntityManagerFactory().getPersistenceUnitUtil();

        Produto resultadoSimples = produtos.findById(id).orElseThrow();
        assertFalse(estado.isLoaded(resultadoSimples, "categoria"));
        entityManager.clear();

        List<Produto> listados = produtos.listarComCategoria();
        assertEquals(2, listados.size());
        assertTrue(listados.stream().allMatch(produto -> estado.isLoaded(produto, "categoria")));
        entityManager.clear();
        assertEquals(List.of("Alimentos", "Papelaria"),
                listados.stream().map(produto -> produto.getCategoria().getNome()).toList());
    }
}
