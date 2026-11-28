# Interpreter

Representa uma gramática pequena como árvore de expressões. Literal e Variavel são expressões terminais. Soma e Produto são regras compostas. Cada nó avalia seus filhos no mesmo contexto.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Interpreter quando o domínio precisa avaliar expressões de uma linguagem pequena, como regras de filtro com `E`, `OU` e comparações. Cada parte da expressão vira um objeto. A expressão inteira pode então ser aplicada a vários registros, cada um com seus respectivos valores.

## Exemplos

A expressão 2 + x, com x igual a 3, produz 5.

**Atenção.** Uma gramática maior pode exigir parser dedicado. Aqui a árvore é construída diretamente.

- [Código dos exemplos](Interpreter.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/interpreter/InterpreterTest.java)

```bash
./mvnw -Dtest=InterpreterTest test
```

## Exercício

Implemente um nó de produto e interprete a expressão (2 + x) × 4.

Resultado esperado. Com x igual a 3, o resultado é 20.

[Solução em `interpretarProduto`](Interpreter.java#L26) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/interpreter/InterpreterTest.java#L19)
