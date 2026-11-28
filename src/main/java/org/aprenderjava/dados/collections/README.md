# List, Set, Map, Queue, Deque e heap

Compara estruturas que representam ordenação, unicidade, associação e prioridade. ArrayList oferece acesso por índice e LinkedHashSet mantém a ordem de inserção. Map associa chaves a valores. ArrayDeque serve como fila ou pilha. PriorityQueue mantém um heap com o menor elemento na cabeça.

## Para que serve

Use `List` para manter itens em sequência, `Set` para eliminar duplicatas e `Map` para pesquisar por uma chave. Uma fila FIFO atende tarefas por ordem de chegada, uma `Deque` permite trabalhar nas duas pontas e uma `PriorityQueue` seleciona primeiro o item de maior prioridade na ordem definida, como a próxima entrega pelo prazo.

## Como funciona

`ArrayList` oferece acesso por índice e precisa deslocar itens em inserções no meio. `LinkedHashSet` elimina duplicatas e mantém a ordem de inserção. `LinkedHashMap` preserva essa ordem para as chaves. Em `PriorityQueue`, o comparador define o elemento da cabeça do heap. Retire com `poll()` sucessivamente para ler por prioridade.

## Exemplos

A lista permite duplicatas, o conjunto as remove, a fila retira primeiro o mais antigo e a pilha retira o último. O heap retorna 1 antes de 3.

**Atenção.** A iteração sobre PriorityQueue não fornece ordem global de prioridade. Extraia com poll para visitar em ordem.

- [Código dos exemplos](Colecoes.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/dados/collections/ColecoesTest.java)

```bash
./mvnw -Dtest=ColecoesTest test
```

## Exercício

Conte a frequência de cada palavra preservando a ordem da primeira ocorrência.

Resultado esperado. java, testes, java produz java=2 e testes=1 nessa ordem.

[Solução em `frequencias`](Colecoes.java#L43) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/dados/collections/ColecoesTest.java#L23)
