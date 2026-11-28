# Fábricas de coleções imutáveis

Cria coleções pequenas com List.of, Set.of e Map.of. Cada fábrica expressa os elementos diretamente e retorna uma coleção que não aceita modificações. List mantém a ordem, Set rejeita duplicatas e Map rejeita chaves duplicadas.

As fábricas of chegaram no Java 9 e as fábricas copyOf no 10.

## Exemplos

O exemplo cria uma lista Java e JVM, um conjunto de versões e um mapa de nomes.

**Atenção.** Essas fábricas rejeitam null. Se os elementos forem mutáveis, o conteúdo interno dos objetos ainda pode mudar.

- [Código dos exemplos](FabricasDeColecoes.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/modernos/fabricascolecoes/FabricasDeColecoesTest.java)

```bash
./mvnw -Dtest=FabricasDeColecoesTest test
```

## Exercício

Capture um instantâneo de uma coleção mutável com List.copyOf e altere a origem.

Resultado esperado. O instantâneo mantém somente Java depois de adicionar JVM à origem.

[Solução em `instantaneo`](FabricasDeColecoes.java#L31) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/modernos/fabricascolecoes/FabricasDeColecoesTest.java#L25)
