# Structured Concurrency (Java 21 preview)

Agrupa subtarefas sob um escopo com política comum de falha. ShutdownOnFailure cancela trabalhos irmãos quando uma subtarefa falha. joinUntil limita a espera. Chame throwIfFailed antes de ler os resultados.

Recurso experimental do JDK 21 (JEP 453). Ative o perfil Maven preview.

## Para que serve

Use concorrência estruturada quando várias subtarefas formam uma única operação com prazo e política de falha comuns. Para montar a página de um pedido, um escopo pode consultar os itens e o envio em paralelo. Se uma etapa indispensável falhar, a política do escopo pode cancelar o trabalho irmão e propagar a falha ao chamador.

## Exemplos

Duas subtarefas calculam 8 e 13. O escopo entrega 21.

**Atenção.** Use try-with-resources e trate interrupção para que o cancelamento seja cooperativo.

- [Código dos exemplos](ConcorrenciaEstruturada.java)
- [Testes do capítulo](../../../../../../../src/preview/test/java/org/aprenderjava/preview/estruturada/ConcorrenciaEstruturadaTest.java)

```bash
./mvnw -Ppreview -Dtest=ConcorrenciaEstruturadaTest test
```

## Exercício

Provoque uma falha após a tarefa irmã iniciar e observe sua interrupção.

Resultado esperado. A causa é falha didática e o observador confirma a interrupção.

[Solução em `cancelarAposFalha`](ConcorrenciaEstruturada.java#L43) · [Teste do exercício](../../../../../../../src/preview/test/java/org/aprenderjava/preview/estruturada/ConcorrenciaEstruturadaTest.java#L22)
