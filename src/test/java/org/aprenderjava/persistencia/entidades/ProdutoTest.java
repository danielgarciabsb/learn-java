package org.aprenderjava.persistencia.entidades;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Exercita as invariantes da entidade antes de envolver o banco. */
class ProdutoTest {

    /** O produto novo pertence à categoria e recebe sua identidade ao ser persistido. */
    @Test
    void criaProdutoComCategoria() {
        var categoria = new Categoria("Papelaria");
        var produto = new Produto("Caderno", 5, categoria);

        assertNull(produto.getId());
        assertNull(categoria.getId());
        assertEquals("Caderno", produto.getNome());
        assertSame(categoria, produto.getCategoria());
        assertEquals("Papelaria", categoria.getNome());
        assertThrows(IllegalArgumentException.class, () -> new Produto("Caneta", -1, categoria));
    }

    /** Uma tentativa inválida preserva o estoque e reservar todas as unidades é permitido. */
    @Test
    void protegeEstoque() {
        var produto = new Produto("Caderno", 5, new Categoria("Papelaria"));

        assertThrows(IllegalArgumentException.class, () -> produto.baixarEstoque(0));
        assertThrows(IllegalStateException.class, () -> produto.baixarEstoque(6));
        assertEquals(5, produto.getEstoque());

        produto.baixarEstoque(5);

        assertEquals(0, produto.getEstoque());
    }
}
