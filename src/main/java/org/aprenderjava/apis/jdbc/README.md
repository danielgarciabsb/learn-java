# JDBC, parâmetros e transações

Executa SQL parametrizado e agrupa alterações em uma transação JDBC. PreparedStatement mantém os dados separados do SQL. ResultSet fornece um cursor. Em uma conexão com autocommit, desative-o para executar várias operações como uma unidade.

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
