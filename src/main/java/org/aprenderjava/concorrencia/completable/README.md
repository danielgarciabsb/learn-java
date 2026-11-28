# CompletableFuture

Compõe etapas assíncronas e trata falhas sem bloquear no meio do pipeline. thenApply transforma um resultado. thenCompose encadeia outra operação assíncrona sem aninhar Futures. thenCombine agrega resultados independentes. exceptionally trata uma conclusão excepcional.

CompletableFuture chegou no Java 8. O exemplo de teste usa failedFuture, adicionado no Java 9.

## Para que serve

Use `CompletableFuture` quando o resultado passa por várias etapas ou depende de operações independentes. Um checkout pode consultar frete e disponibilidade em paralelo, juntar os resultados e então obter o prazo final. Cada etapa pode tratar suas falhas ou propagá-las ao chamador.

## Exemplos

Duas tarefas de valores 8 e 13 são combinadas e produzem Java 21.

**Atenção.** Async sem executor explícito pode usar o pool comum. Para controlar o ciclo de vida, forneça um executor e encerre-o após o uso.

- [Código dos exemplos](ComposicaoAssincrona.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/concorrencia/completable/ComposicaoAssincronaTest.java)

```bash
./mvnw -Dtest=ComposicaoAssincronaTest test
```

## Exercício

Converta apenas uma falha de cálculo conhecida em um fallback.

Resultado esperado. O erro didático vira resultado padrão e o resultado válido continua intacto.

[Solução em `comFallback`](ComposicaoAssincrona.java#L41) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/concorrencia/completable/ComposicaoAssincronaTest.java#L23)
