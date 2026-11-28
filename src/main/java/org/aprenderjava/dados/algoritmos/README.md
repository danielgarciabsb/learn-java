# Busca e ordenação

Contrasta busca linear, busca binária e merge sort. A busca linear funciona em O(n). A binária elimina metade do intervalo a cada comparação e custa O(log n) em um array ordenado. Merge sort divide, ordena e intercala em O(n log n), usando memória auxiliar O(n).

## Para que serve

Use busca linear para procurar dados sem ordenação, como um item em um lote recém-importado. Use busca binária para consultas em dados já ordenados. Uma ordenação estável como merge sort é útil para classificar registros por uma chave preservando a ordem anterior entre registros com o mesmo valor.

## Como funciona

A busca binária compara o elemento central e descarta metade do intervalo a cada passo, por isso depende da ordem da entrada. Merge sort divide a faixa até sobrar um item e depois intercala as duas metades em ordem. No exemplo, escolher o lado esquerdo no empate preserva a ordem relativa, e o mesmo buffer auxiliar é reaproveitado na recursão.

## Exemplos

Ambas as buscas encontram 5 no índice 2 de {1, 3, 5} e retornam −1 quando não há correspondência.

**Atenção.** Busca binária exige que a ordem da entrada seja compatível com a comparação usada.

- [Código dos exemplos](BuscaEOrdenacao.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/dados/algoritmos/BuscaEOrdenacaoTest.java)

```bash
./mvnw -Dtest=BuscaEOrdenacaoTest test
```

## Exercício

Implemente merge sort sem alterar o array recebido.

Resultado esperado. {4, 1, 4, -2} resulta em {-2, 1, 4, 4} e a entrada permanece intacta.

[Solução em `mergeSort`](BuscaEOrdenacao.java#L55) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/dados/algoritmos/BuscaEOrdenacaoTest.java#L23)
