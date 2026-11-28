package org.aprenderjava.persistencia.repositorios;

import java.util.List;
import org.aprenderjava.persistencia.entidades.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/** Demonstra CRUD, derivação de consultas e carregamento explícito com Spring Data JPA. */
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    /**
     * Busca por parte do nome independentemente de maiúsculas e minúsculas.
     *
     * @param trecho parte do nome a procurar
     * @return produtos ordenados por nome e, em caso de empate, por identificador
     */
    List<Produto> findByNomeContainingIgnoreCaseOrderByNomeAscIdAsc(String trecho);

    /**
     * Carrega produtos e suas categorias na consulta usada para montar o catálogo.
     *
     * @return produtos ordenados por nome e identificador com suas categorias inicializadas
     */
    @Query("select p from Produto p join fetch p.categoria order by p.nome, p.id")
    List<Produto> listarComCategoria();
}
