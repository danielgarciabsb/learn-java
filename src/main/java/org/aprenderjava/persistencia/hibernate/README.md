# Hibernate e o contexto de persistência

Jakarta Persistence, também chamada de JPA, especifica o mapeamento objeto-relacional (ORM) e define a API `EntityManager`. Hibernate ORM é a implementação usada pelo projeto. Ele traduz operações e consultas em SQL para a base, carrega linhas em objetos e acompanha mudanças nessas instâncias. `Session` é a API específica do Hibernate. [Guia do Hibernate ORM](https://docs.hibernate.org/stable/orm/userguide/html_single/) · [API de `EntityManager`](https://jakarta.ee/specifications/persistence/3.2/apidocs/jakarta.persistence/jakarta/persistence/EntityManager.html)

## Para que serve

Entender o contexto de persistência ajuda a explicar quando uma alteração em Java chega ao banco, por que duas buscas podem devolver o mesmo objeto e por que uma edição pode ser rejeitada quando outra transação modificou o mesmo registro.

## Como funciona

| Estado | Como aparece no exemplo |
| --- | --- |
| Novo ou transiente | O código constrói o produto com `new`. Ele ainda está fora do contexto. |
| Gerenciado | `persist()` associa a instância ao contexto, ou `find()` carrega uma entidade gerenciada. |
| Destacado (*detached*) | `detach()` desassocia uma instância. `clear()` desassocia todas do contexto. |
| Removido | `remove()` marca uma entidade gerenciada para exclusão. |

Para um mesmo tipo e ID, o contexto mantém uma única instância gerenciada. No teste, a busca por `EntityManager` e a busca pela `Session` obtida com `unwrap()` devolvem o mesmo objeto. Esse comportamento é chamado de cache de primeiro nível e tem o escopo do contexto. [API de `EntityManager`](https://jakarta.ee/specifications/persistence/3.2/apidocs/jakarta.persistence/jakarta/persistence/EntityManager.html)

No *dirty checking*, o Hibernate identifica alterações nas entidades gerenciadas e as sincroniza na execução do *flush*. O `flush()` envia as alterações ao banco dentro da transação, e o commit confirma a transação. Um rollback ainda pode desfazer SQL já enviado. Alterações locais em uma entidade destacada ficam fora do acompanhamento automático. `merge()` copia o estado para uma instância gerenciada e devolve essa instância. [Guia do Hibernate ORM](https://docs.hibernate.org/stable/orm/userguide/html_single/)

Com `@Version`, a gravação verifica se a versão ainda é a esperada. O teste destaca uma cópia, grava uma mudança por outra instância e tenta mesclar a cópia antiga. A mesclagem ou a sincronização detecta o conflito e lança `OptimisticLockException`. [Especificação Jakarta Persistence](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2.html)

## Exemplos

O teste consulta o mesmo produto pelas duas APIs. Outro teste baixa o estoque com a entidade gerenciada, faz flush e limpa o contexto para consultar o resultado no banco.

- [Código do exemplo](ContextoDePersistencia.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/persistencia/hibernate/ContextoDePersistenciaTest.java)

```bash
./mvnw -Dtest=ContextoDePersistenciaTest test
```

## Exercício

Guarde uma cópia destacada de um produto, atualize o produto gerenciado e tente mesclar a cópia antiga.

Resultado esperado. A versão antiga é rejeitada com `OptimisticLockException`.

[Solução no teste `rejeitaVersaoAntigaAoMesclar`](../../../../../../../src/test/java/org/aprenderjava/persistencia/hibernate/ContextoDePersistenciaTest.java#L53)
