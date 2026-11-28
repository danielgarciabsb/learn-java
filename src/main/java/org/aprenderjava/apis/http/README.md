# Cliente HTTP do JDK

Envia requisições síncronas e assíncronas com HttpClient. HttpRequest descreve a requisição. BodyHandlers.ofString interpreta o corpo. sendAsync devolve um CompletableFuture com a resposta.

HttpClient se tornou definitivo no Java 11. Os testes usam o fechamento de HttpClient disponível no JDK 21.

## Exemplos

O servidor local de teste devolve Java e status 200 para /curso.

**Atenção.** Um status 404 é uma resposta normal para o cliente. Cabe à aplicação decidir tratá-lo como falha.

- [Código dos exemplos](ClienteHttp.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/apis/http/ClienteHttpTest.java)

```bash
./mvnw -Dtest=ClienteHttpTest test
```

## Exercício

Implemente uma leitura assíncrona que exija status 200.

Resultado esperado. A rota conhecida entrega Java. Uma rota inexistente completa o Future com erro.

[Solução em `lerComSucesso`](ClienteHttp.java#L37) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/apis/http/ClienteHttpTest.java#L60)
