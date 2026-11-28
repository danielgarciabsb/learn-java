package org.aprenderjava.persistencia.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.util.Objects;

/** Produto persistente que protege a quantidade de estoque disponível. */
@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long versao;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private int estoque;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    /** Construtor usado pelo provedor JPA na materialização da entidade. */
    protected Produto() {
    }

    /**
     * Cria um produto com uma categoria e um estoque inicial válido.
     *
     * @param nome nome exibido no catálogo
     * @param estoque quantidade inicial disponível
     * @param categoria categoria do produto
     * @throws IllegalArgumentException se o estoque inicial for negativo
     */
    public Produto(String nome, int estoque, Categoria categoria) {
        if (estoque < 0) {
            throw new IllegalArgumentException("O estoque inicial deve ser maior ou igual a zero");
        }
        this.nome = Objects.requireNonNull(nome, "O nome do produto é obrigatório");
        this.estoque = estoque;
        this.categoria = Objects.requireNonNull(categoria, "A categoria do produto é obrigatória");
    }

    /**
     * Retira unidades disponíveis segundo a regra de estoque do produto.
     *
     * @param quantidade número de unidades a reservar
     * @throws IllegalArgumentException se a quantidade não for positiva
     * @throws IllegalStateException se não houver unidades suficientes
     */
    public void baixarEstoque(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade da reserva deve ser positiva");
        }
        if (quantidade > estoque) {
            throw new IllegalStateException("Estoque insuficiente para " + nome);
        }
        estoque -= quantidade;
    }

    /** {@return identificador gerado pelo banco ou nulo para um produto novo} */
    public Long getId() {
        return id;
    }

    /** {@return versão gerenciada pelo provedor JPA} */
    public Long getVersao() {
        return versao;
    }

    /** {@return nome exibido no catálogo} */
    public String getNome() {
        return nome;
    }

    /** {@return unidades ainda disponíveis} */
    public int getEstoque() {
        return estoque;
    }

    /** {@return categoria associada ao produto} */
    public Categoria getCategoria() {
        return categoria;
    }
}
