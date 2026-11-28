# JDBC, parâmetros e transações

Executa SQL parametrizado e agrupa alterações em uma transação JDBC. PreparedStatement mantém os dados separados do SQL. ResultSet fornece um cursor. Em uma conexão com autocommit, desative-o para executar várias operações como uma unidade.

## Para que serve

Use JDBC quando quiser enviar SQL diretamente ao banco, como gerar um relatório ou gravar dados de uma importação. Passe valores ao `PreparedStatement` por parâmetros. Use transações quando as alterações precisam ser confirmadas juntas, como gravar um pedido e os seus itens.

## Como funciona

Uma `Connection` carrega o estado da transação. Com autocommit desativado, várias alterações aguardam o mesmo `commit`. Um `rollback` desfaz as que ainda estão pendentes. Um `PreparedStatement` recebe SQL com posições `?` e vincula os valores separadamente. Para consultar, avance o cursor com `ResultSet.next()` antes de ler as colunas da linha atual.

JDBC também é a API usada pelo Hibernate para enviar SQL ao banco. Veja como o ORM mapeia os objetos e sincroniza mudanças no contexto de persistência. [Capítulo de Hibernate](../../persistencia/hibernate/README.md)

## Exemplos

O teste insere e encontra o tema Java em H2 em memória.

**Atenção.** Feche statements e cursores. Uma falha deve provocar rollback antes de voltar a ativar autocommit.

- [Código dos exemplos](ConsultasJdbc.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/apis/jdbc/ConsultasJdbcTest.java)

```bash
./mvnw -Dtest=ConsultasJdbcTest test
```

## Exercício

Registre dois temas atomicamente e force uma chave duplicada na segunda inserção.

Resultado esperado. Quando a segunda inserção falha, a primeira também é revertida.

[Solução em `inserirDois`](ConsultasJdbc.java#L57) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/apis/jdbc/ConsultasJdbcTest.java#L44)
