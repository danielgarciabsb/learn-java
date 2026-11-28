# DAO com EntityManager e JPQL

DAO significa *Data Access Object*. O padrão encapsula a implementação do acesso à fonte de dados atrás de operações que a aplicação consegue chamar. Assim, uma mudança na forma de consultar o estoque pode ficar concentrada na camada de persistência.

Um DAO costuma expor operações orientadas aos dados, como consultar um relatório ou executar uma atualização específica. Um repositório costuma expor operações orientadas às entidades do domínio, como carregar um produto pelo identificador. As responsabilidades se sobrepõem. Um repositório Spring Data pode assumir o papel de acesso a dados sem exigir uma classe DAO adicional.

## Para que serve

Use um DAO quando precisar implementar explicitamente o acesso aos dados. Por exemplo, um relatório solicita os produtos com estoque abaixo de determinado limite. O chamador fornece o limite, e o DAO conhece a consulta e a ordenação.

## Como funciona

`ProdutoDao` é uma classe registrada como bean pela anotação `@Repository`. Ela recebe por construtor o `EntityManager` compartilhado pelo Spring e usa o contexto associado à transação ativa. O estereótipo também identifica o componente para tradução de exceções de persistência quando esse suporte está configurado. [Estereótipos do Spring](https://docs.spring.io/spring-framework/reference/core/beans/classpath-scanning.html)

O método `listarAbaixoDe()` usa JPQL e uma consulta tipada em `Produto`. JPQL expressa a busca com os nomes das entidades e dos atributos, como `p.estoque`, e o Hibernate gera o SQL correspondente. `setParameter()` vincula o valor de `:limite` ao parâmetro da consulta. [Especificação Jakarta Persistence](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2.html)

Neste projeto há duas formas de organizar o acesso. No DAO você escreve a consulta e chama o `EntityManager` diretamente. No repositório Spring Data JPA, a infraestrutura implementa operações comuns a partir de uma interface. O service usa o repositório, e o DAO é exercitado de forma independente. [Capítulo de repositórios](../repositorios/README.md)

## Exemplos

O teste grava estoques de 1, 2, 2 e 3 unidades. Com limite 3, a consulta devolve os produtos com 1 e 2 unidades, em ordem crescente de estoque e de ID.

- [Código do DAO](ProdutoDao.java)
- [Teste do capítulo](../../../../../../../src/test/java/org/aprenderjava/persistencia/dao/ProdutoDaoTest.java)

```bash
./mvnw -Dtest=ProdutoDaoTest test
```

## Exercício

Use o limite de 1 unidade no conjunto de produtos do teste.

Resultado esperado. A lista fica vazia porque o menor estoque é exatamente 1.

[Solução em `listarAbaixoDe`](ProdutoDao.java#L31) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/persistencia/dao/ProdutoDaoTest.java#L29)
