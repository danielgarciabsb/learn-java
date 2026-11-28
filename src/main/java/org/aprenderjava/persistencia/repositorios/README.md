# Repositórios Spring Data JPA

Um repositório concentra operações de persistência em um contrato que o restante da aplicação pode usar. No Spring Data JPA, uma interface informa o tipo da entidade e o tipo de seu ID. A infraestrutura cria a implementação em tempo de execução.

## Para que serve

Use um repositório para gravar, buscar e excluir entidades, além de declarar consultas recorrentes. A busca por um produto na reserva usa `findById()`. A listagem do catálogo usa uma consulta que também carrega as categorias.

## Como funciona

`ProdutoRepository` estende `JpaRepository<Produto, Long>` e recebe operações como `save()`, `findById()` e `deleteById()`. Ao salvar, o Spring Data decide entre persistir uma entidade nova e mesclar uma existente. O método `findByNomeContainingIgnoreCaseOrderByNomeAscIdAsc()` expressa no nome o filtro e a ordenação. `@Query` define explicitamente o JPQL da listagem. [Persistência de entidades com Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/jpa/entity-persistence.html) · [Consultas Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html)

### Carregamento lazy e problema N+1

Com uma busca que carrega apenas os produtos, acessar uma categoria lazy pode gerar outra consulta. Uma lista de N produtos com categorias distintas pode acabar com uma consulta para os produtos e até N consultas adicionais para suas categorias. A consulta `listarComCategoria()` usa `join fetch` para carregar a associação desde a leitura inicial. O teste verifica que as categorias continuam acessíveis depois de limpar o contexto. Para outros casos, o Spring Data também permite declarar um plano de carregamento com `@EntityGraph`. [Consultas Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html)

## Exemplos

O teste grava um produto, busca por parte do nome ignorando maiúsculas e remove a entidade. Outro teste compara o estado da categoria em `findById()` com o da consulta de catálogo.

- [Código do repositório](ProdutoRepository.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/persistencia/repositorios/ProdutoRepositoryTest.java)

```bash
./mvnw -Dtest=ProdutoRepositoryTest test
```

## Exercício

Liste os produtos e leia o nome das categorias depois de limpar o contexto de persistência.

Resultado esperado. A consulta com `join fetch` já inicializou as categorias e os nomes permanecem disponíveis.

[Solução em `listarComCategoria`](ProdutoRepository.java#L25) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/persistencia/repositorios/ProdutoRepositoryTest.java#L49)
