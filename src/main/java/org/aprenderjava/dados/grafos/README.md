# Grafos, BFS e DFS

Percorre um grafo com lista de adjacências por largura e por profundidade. BFS mantém uma fila e visita por distância em número de arestas. DFS desce pelo primeiro vizinho antes de avançar para o próximo. Com lista de adjacências, ambos custam O(V + E).

## Para que serve

Use grafos para representar conexões, como estações ligadas por linhas ou dependências entre módulos. A busca em largura (BFS) encontra um caminho com menos ligações quando todas têm o mesmo custo. A busca em profundidade (DFS) explora um ramo por vez, o que ajuda a visitar dependências e identificar ciclos.

## Exemplos

Em um grafo com ciclo, BFS visita A, B, C, D. DFS visita A, B, D, C.

**Atenção.** O conjunto de visitados evita revisitar vértices em ciclos.

- [Código dos exemplos](PercursosEmGrafos.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/dados/grafos/PercursosEmGrafosTest.java)

```bash
./mvnw -Dtest=PercursosEmGrafosTest test
```

## Exercício

Faça a visita em profundidade registrando os vértices em pré-ordem.

Resultado esperado. Partir de A deve produzir A, B, D, C.

[Solução em `emProfundidade`](PercursosEmGrafos.java#L41) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/dados/grafos/PercursosEmGrafosTest.java#L21)
