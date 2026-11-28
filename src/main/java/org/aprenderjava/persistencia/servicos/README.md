# Services Spring, regras de negócio e transações

Um service de aplicação expõe operações do negócio. Ele integra as etapas de um caso de uso, como localizar produtos, aplicar regras de reserva e confirmar todas as mudanças em uma transação.

## Para que serve

Use a camada de serviço para regras que exigem coordenar vários objetos ou passos. Aqui, `EstoqueService` exige que a reserva do lote seja atômica. A entidade `Produto` protege a regra que depende do próprio estado, como impedir estoque negativo. Um controller pode traduzir entradas e saídas HTTP, e o repositório executa as operações de acesso aos dados.

## Como funciona

`@Service` identifica a classe para o Spring descobrir e instanciar. A injeção por construtor deixa explícito que o service precisa de `ProdutoRepository`. A anotação `@Transactional` no método público delimita a unidade de trabalho. Com a propagação padrão `REQUIRED`, o método participa de uma transação ativa ou cria uma nova. [Transações no Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html)

No modo padrão, o Spring intercepta chamadas ao bean pelo proxy transacional. Uma chamada de um método para outro do mesmo objeto não passa por esse proxy. Por padrão, uma `RuntimeException` ou um `Error` que escapa da operação provoca rollback. Para pedir rollback por uma exceção checada específica, declare `rollbackFor` quando fizer sentido para o caso de uso. [Como o Spring aplica `@Transactional`](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html)

No lote, o repositório carrega os produtos como entidades gerenciadas dentro da transação. O Hibernate detecta as baixas no flush. Se o segundo produto não tiver estoque suficiente, a exceção sai do método e a primeira baixa também é desfeita. [Capítulo de Hibernate](../hibernate/README.md)

A leitura usa `@Transactional(readOnly = true)` como indicação ao provedor e monta `ProdutoResumo`, um DTO com os dados do catálogo, enquanto o contexto está ativo. A aplicação usa `spring.jpa.open-in-view=false` para que a camada web receba dados já preparados e o acesso lazy fique dentro do fluxo transacional. [Transações no Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html) · [Configuração JPA no Spring Boot](https://docs.spring.io/spring-boot/reference/data/sql.html)

## Exemplos

Os testes chamam o bean injetado pelo Spring. A preparação, a reserva e a leitura de verificação usam transações distintas. As verificações leem o estado confirmado no banco depois do retorno do service.

- [Código do service](EstoqueService.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/persistencia/servicos/EstoqueServiceTest.java)

```bash
./mvnw -Dtest=EstoqueServiceTest test
```

## Exercício

Reserve 2 unidades de dois produtos no mesmo lote. Dê ao primeiro 5 unidades disponíveis e ao segundo apenas 1. Após a falha, consulte novamente os dois no banco.

Resultado esperado. O primeiro continua com 5 unidades e o segundo com 1.

[Solução em `reservar`](EstoqueService.java#L34) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/persistencia/servicos/EstoqueServiceTest.java#L50)
