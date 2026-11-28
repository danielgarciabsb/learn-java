# Lambdas e referências a métodos

Modela funções como valores com interfaces funcionais do Java 8. Uma lambda implementa o método abstrato de uma interface funcional. Use Predicate para testar uma condição, Function para transformar e Comparator para ordenar. Referências a métodos podem expressar a mesma operação.

Lambdas, referências a métodos e java.util.function chegaram no Java 8.

## Para que serve

Use lambdas para passar uma regra a um método, como filtrar produtos disponíveis ou escolher a ordem de uma lista. Quando a regra apenas chama um método existente, uma referência como `Produto::preco` deixa a operação explícita e pode ser reutilizada em um `Comparator`.

## Como funciona

O compilador usa o tipo esperado para associar a lambda ao único método abstrato da interface funcional. Em `Predicate<String>`, a expressão fornece a implementação de `test`. Variáveis locais capturadas precisam ser finais ou efetivamente finais. A regra vale para a variável capturada, enquanto o objeto referenciado pode continuar mutável.

## Exemplos

O predicado seleciona java e jdk. A referência String::length mede cada palavra e o pipeline produz java tem 4 e jdk tem 3.

**Atenção.** Variáveis locais capturadas precisam ser efetivamente finais. Isso não torna o estado do objeto referenciado imutável.

- [Código dos exemplos](Lambdas.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/funcional/lambdas/LambdasTest.java)

```bash
./mvnw -Dtest=LambdasTest test
```

## Exercício

Adicione uma ordenação estável usando Comparator por comprimento.

Resultado esperado. A lista [java, io, nio] produz [io, nio, java].

[Solução em `porComprimento`](Lambdas.java#L37) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/funcional/lambdas/LambdasTest.java#L21)
