# Árvores binárias de busca

Insere valores e percorre uma árvore binária de busca. Cada nó guarda valores menores à esquerda e maiores à direita. O percurso em ordem visita esquerda, raiz e direita. Uma árvore sem balanceamento pode degenerar e ter altura O(n).

## Exemplos

Inserir 3, 1, 4 e 2 produz o percurso 1, 2, 3, 4.

**Atenção.** Uma árvore de busca simples não tem as garantias de uma árvore balanceada como a usada em TreeMap.

- [Código dos exemplos](ArvoreBinaria.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/dados/arvores/ArvoreBinariaTest.java)

```bash
./mvnw -Dtest=ArvoreBinariaTest test
```

## Exercício

Escreva uma consulta de presença que descarte uma subárvore a cada comparação.

Resultado esperado. O valor 2 está presente e 7 está ausente.

[Solução em `contem`](ArvoreBinaria.java#L30) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/dados/arvores/ArvoreBinariaTest.java#L21)
