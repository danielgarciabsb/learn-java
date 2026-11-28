package org.aprenderjava.persistencia.servicos;

import java.util.List;
import java.util.NoSuchElementException;
import org.aprenderjava.persistencia.entidades.Produto;
import org.aprenderjava.persistencia.repositorios.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Coordena os casos de uso de reserva de estoque e consulta do catálogo. */
@Service
public class EstoqueService {

    private final ProdutoRepository produtos;

    /**
     * Recebe o repositório gerado pelo Spring Data JPA.
     *
     * @param produtos acesso persistente aos produtos
     */
    public EstoqueService(ProdutoRepository produtos) {
        this.produtos = produtos;
    }

    /**
     * Reserva todos os itens do lote em uma única transação.
     *
     * @param itens produtos e quantidades a reservar
     * @throws NoSuchElementException se um produto não existir
     * @throws IllegalArgumentException se uma quantidade não for positiva
     * @throws IllegalStateException se um produto não tiver estoque suficiente
     */
    @Transactional
    public void reservar(List<ItemReserva> itens) {
        for (ItemReserva item : itens) {
            Produto produto = produtos.findById(item.produtoId())
                    .orElseThrow(() -> new NoSuchElementException("Produto inexistente: " + item.produtoId()));
            produto.baixarEstoque(item.quantidade());
        }
    }

    /**
     * Projeta o catálogo durante a transação de leitura.
     *
     * @return resumos de produtos prontos para uso pelo chamador
     */
    @Transactional(readOnly = true)
    public List<ProdutoResumo> listarCatalogo() {
        return produtos.listarComCategoria().stream()
                .map(produto -> new ProdutoResumo(produto.getId(), produto.getNome(),
                        produto.getEstoque(), produto.getCategoria().getNome()))
                .toList();
    }

    /**
     * Entrada de um item da reserva.
     *
     * @param produtoId identificador do produto
     * @param quantidade número de unidades solicitado
     */
    public record ItemReserva(long produtoId, int quantidade) {
    }

    /**
     * DTO com os campos do produto usados no catálogo.
     *
     * @param id identificador do produto
     * @param nome nome do produto
     * @param estoque quantidade disponível
     * @param categoria nome da categoria
     */
    public record ProdutoResumo(long id, String nome, int estoque, String categoria) {
    }
}
