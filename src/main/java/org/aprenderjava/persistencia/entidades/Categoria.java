package org.aprenderjava.persistencia.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Objects;

/** Classificação de produtos com identidade persistente própria. */
@Entity
@Table(name = "categoria")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    /** Construtor usado pelo provedor JPA na materialização da entidade. */
    protected Categoria() {
    }

    /**
     * Cria uma categoria nova.
     *
     * @param nome nome exibido no catálogo
     */
    public Categoria(String nome) {
        this.nome = Objects.requireNonNull(nome, "O nome da categoria é obrigatório");
    }

    /** {@return identificador gerado pelo banco ou nulo para uma categoria nova} */
    public Long getId() {
        return id;
    }

    /** {@return nome exibido no catálogo} */
    public String getNome() {
        return nome;
    }
}
