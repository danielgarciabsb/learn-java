# String, Unicode e StringBuilder

Manipula texto e distingue unidades UTF-16 de pontos de código. String é imutável. Use equals para comparar conteúdo e StringBuilder para acumular trechos em uma sequência mutável.

## Para que serve

Use `String` para armazenar e comparar nomes, mensagens e identificadores. Use `StringBuilder` quando estiver montando texto em etapas, como ao gerar várias linhas de um relatório. Ao cortar um texto que pode conter emojis, considere os pontos de código para evitar separar um par UTF-16.

## Como funciona

`String.equals` compara o conteúdo em unidades UTF-16. `length()` conta essas unidades, e um ponto de código fora do plano básico ocupa duas delas. Conte pontos de código com `codePointCount` quando essa for a unidade desejada. `StringBuilder.append()` altera o acumulador, e `toString()` entrega uma string imutável com o conteúdo atual.

## Exemplos

O primeiro exemplo conta três unidades UTF-16 e dois pontos de código em A seguido de um emoji. O segundo gera Java 21.

**Atenção.** Usar length como contagem de caracteres visíveis pode cortar um par substituto ou ignorar a composição de caracteres.

- [Código dos exemplos](Textos.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/fundamentos/strings/TextosTest.java)

```bash
./mvnw -Dtest=TextosTest test
```

## Exercício

Extraia o primeiro ponto de código como String e aceite a entrada vazia.

Resultado esperado. 😀Java retorna 😀 e a entrada vazia retorna uma string vazia.

[Solução em `primeiroPontoDeCodigo`](Textos.java#L36) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/fundamentos/strings/TextosTest.java#L22)
