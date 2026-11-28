# Foreign Function & Memory (Java 21 preview)

Aloca memória local em uma arena e acessa o segmento com um layout. Arena controla a vida do segmento. ValueLayout define a forma de leitura e escrita.

Recurso experimental do JDK 21 (JEP 442). Ative o perfil Maven preview.

## Exemplos

Uma célula JAVA_INT armazena e devolve 21.

**Atenção.** O segmento deixa de aceitar acesso quando sua arena é fechada.

- [Código dos exemplos](MemoriaEstrangeira.java)
- [Testes do capítulo](../../../../../../../src/preview/test/java/org/aprenderjava/preview/memoriaestrangeira/MemoriaEstrangeiraTest.java)

```bash
./mvnw -Ppreview -Dtest=MemoriaEstrangeiraTest test
```

## Exercício

Armazene dois inteiros em posições distintas e some os valores.

Resultado esperado. 8 e 13 resultam em 21.

[Solução em `somarCelulas`](MemoriaEstrangeira.java#L31) · [Teste do exercício](../../../../../../../src/preview/test/java/org/aprenderjava/preview/memoriaestrangeira/MemoriaEstrangeiraTest.java#L19)
