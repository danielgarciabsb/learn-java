# Anotações e reflexão

Inspeciona um tipo e lê metadados em tempo de execução. O objeto Class descreve o tipo. Uma anotação com RetentionPolicy.RUNTIME fica disponível para reflexão. O exemplo inspeciona métodos que a classe declarou explicitamente.

## Para que serve

Use anotações para declarar informações que uma ferramenta ou framework pode interpretar, como indicar que um método deve ser descoberto como teste. A reflexão permite consultar esses metadados em execução quando os tipos não são conhecidos antecipadamente.

## Como funciona

`@Target` limita os lugares em que uma anotação pode aparecer. `@Retention(RUNTIME)` permite que a JVM ofereça essa anotação à reflexão. Um objeto `Class` dá acesso aos metadados. `getDeclaredMethods()` enumera o que o tipo declara, e `isAnnotationPresent()` permite filtrar apenas os métodos que carregam a anotação desejada.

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
