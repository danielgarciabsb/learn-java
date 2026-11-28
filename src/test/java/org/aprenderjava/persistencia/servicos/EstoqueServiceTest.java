package org.aprenderjava.persistencia.servicos;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import org.aprenderjava.persistencia.repositorios.ProdutoRepository;
import org.aprenderjava.persistencia.servicos.EstoqueService.ItemReserva;
import org.aprenderjava.persistencia.servicos.EstoqueService.ProdutoResumo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import static org.aprenderjava.persistencia.DadosDeTeste.persistirProduto;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Exercita o service injetado pelo Spring e verifica o estado após o fim das transações. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
class EstoqueServiceTest {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private PlatformTransactionManager gerenciadorDeTransacoes;

    @Autowired
    private EstoqueService estoque;

    @Autowired
    private ProdutoRepository produtos;

    /** A chamada pelo proxy confirma a baixa dos dois produtos no fim da transação. */
    @Test
    void confirmaReservaComDoisProdutos() {
        long caneta = criarProduto("Caneta para reserva", 5);
        long caderno = criarProduto("Caderno para reserva", 3);

        estoque.reservar(List.of(new ItemReserva(caneta, 2), new ItemReserva(caderno, 3)));

        assertEquals(3, estoquePersistido(caneta));
        assertEquals(0, estoquePersistido(caderno));
    }

    /** A falha no segundo item impede que a baixa do primeiro seja confirmada. */
    @Test
    void desfazLoteQuandoFaltaEstoqueNoSegundoProduto() {
        long caneta = criarProduto("Caneta para rollback", 5);
        long caderno = criarProduto("Caderno para rollback", 1);

        var falha = assertThrows(IllegalStateException.class,
                () -> estoque.reservar(List.of(new ItemReserva(caneta, 2), new ItemReserva(caderno, 2))));
        assertEquals("Estoque insuficiente para Caderno para rollback", falha.getMessage());

        assertEquals(5, estoquePersistido(caneta));
        assertEquals(1, estoquePersistido(caderno));
    }

    /** O catálogo devolve dados prontos para o chamador usar após a transação. */
    @Test
    void devolveDtoComCategoria() {
        long id = criarProduto("Marca-texto para catálogo", 4);

        assertTrue(estoque.listarCatalogo().contains(new ProdutoResumo(id, "Marca-texto para catálogo", 4, "Papelaria")));
    }

    /** Confirma a preparação dos dados antes de testar a transação do service. */
    private long criarProduto(String nome, int quantidade) {
        return new TransactionTemplate(gerenciadorDeTransacoes)
                .execute(transacao -> persistirProduto(entityManager, nome, quantidade, "Papelaria").getId());
    }

    /** Consulta o estado confirmado após a chamada ao service. */
    private int estoquePersistido(long id) {
        return produtos.findById(id).orElseThrow().getEstoque();
    }
}
