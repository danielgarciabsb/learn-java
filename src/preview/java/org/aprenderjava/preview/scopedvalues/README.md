# Scoped Values (Java 21 preview)

Disponibiliza contexto dentro de uma vinculação delimitada. Uma vinculação aninhada pode sombrear a anterior. Ao sair, a vinculação anterior é restaurada.

Recurso experimental do JDK 21 (JEP 446). Ative o perfil Maven preview.

## Para que serve

Use `ScopedValue` para disponibilizar contexto somente durante um trecho de execução. Por exemplo, o código que atende uma requisição pode vincular um identificador de rastreamento, e métodos chamados dentro desse escopo podem usá-lo nos logs. Ao sair do escopo, a vinculação anterior é restaurada.

## Exemplos

O valor Java fica acessível dentro do escopo e a chave volta a ficar desvinculada ao fim.

**Atenção.** ScopedValue garante a vinculação, mas um objeto mutável continua mutável.

- [Código dos exemplos](ValoresDeEscopo.java)
- [Testes do capítulo](../../../../../../../src/preview/test/java/org/aprenderjava/preview/scopedvalues/ValoresDeEscopoTest.java)

```bash
./mvnw -Ppreview -Dtest=ValoresDeEscopoTest test
```

## Exercício

Leia o valor antes, durante e depois de vincular JVM sob o escopo Java.

Resultado esperado. As leituras mostram Java, JVM, Java.

[Solução em `sombrear`](ValoresDeEscopo.java#L39) · [Teste do exercício](../../../../../../../src/preview/test/java/org/aprenderjava/preview/scopedvalues/ValoresDeEscopoTest.java#L22)
