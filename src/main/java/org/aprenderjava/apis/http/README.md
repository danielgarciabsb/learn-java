# Cliente HTTP do JDK

Envia requisições síncronas e assíncronas com HttpClient. HttpRequest descreve a requisição. BodyHandlers.ofString interpreta o corpo. sendAsync devolve um CompletableFuture com a resposta.

HttpClient se tornou definitivo no Java 11. Os testes usam o fechamento de HttpClient disponível no JDK 21.

## Para que serve

Use `HttpClient` para consumir outro serviço por HTTP, como consultar uma transportadora pelo prazo de entrega. Configure prazos, examine o status da resposta e escolha uma chamada assíncrona quando puder avançar com outras tarefas enquanto a resposta chega.

## Como funciona

`HttpRequest` contém endereço, método, cabeçalhos e eventual corpo. `HttpClient` realiza a troca e entrega um `HttpResponse` cujo corpo é convertido pelo handler escolhido. Um `404` chega normalmente como resposta. Uma falha de transporte chega como exceção ou como conclusão excepcional no futuro devolvido por `sendAsync`.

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
