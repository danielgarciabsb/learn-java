# Anotações e reflexão

Inspeciona um tipo e lê metadados em tempo de execução. O objeto Class descreve o tipo. Uma anotação com RetentionPolicy.RUNTIME fica disponível para reflexão. O exemplo inspeciona métodos que a classe declarou explicitamente.

## Exemplos

O tipo Curso tem a anotação Tema com valor Java.

**Atenção.** Não conte com a ordem que getDeclaredMethods retorna. Ordene os resultados quando a ordem fizer parte do contrato.

- [Código dos exemplos](Metadados.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/apis/reflexao/MetadadosTest.java)

```bash
./mvnw -Dtest=MetadadosTest test
```

## Exercício

Liste somente os métodos marcados com Tema em ordem alfabética.

Resultado esperado. Os métodos bytecode e sintaxe aparecem. interno fica de fora.

[Solução em `metodosAnotados`](Metadados.java#L32) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/apis/reflexao/MetadadosTest.java#L21)
