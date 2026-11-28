# Interpreter

Representa uma gramática pequena como árvore de expressões. Literal e Variavel são expressões terminais. Soma e Produto são regras compostas. Cada nó avalia seus filhos no mesmo contexto.

Este padrão faz parte dos 23 padrões do catálogo GoF.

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
