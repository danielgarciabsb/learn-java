# Arrays e matrizes

Percorre arrays, copia elementos e calcula a soma de uma matriz irregular. Arrays têm tamanho fixo e índices a partir de zero. Um int[][] contém referências a linhas de comprimentos possivelmente diferentes.

## Para que serve

Use um array quando o tamanho é conhecido, como os 12 valores mensais de um ano. Use uma matriz para representar dados com linhas e colunas, como um tabuleiro ou as notas de cada turma. Uma cópia das linhas permite editar um cenário sem alterar os dados de origem.

## Como funciona

O tamanho é fixado na criação do array. O acesso por índice é direto e o Java verifica se o índice está entre zero e `length - 1`. Em `int[][]`, cada posição do array externo guarda a referência para uma linha. Clonar só o array externo copia essas referências, portanto a cópia independente clona também cada linha.

## Exemplos

O exemplo copia um vetor, altera apenas a cópia e soma as linhas {1, 2} e {3}.

**Atenção.** Clonar apenas o array externo de uma matriz ainda compartilha suas linhas.

- [Código dos exemplos](ArraysEMatrizes.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/fundamentos/arrays/ArraysEMatrizesTest.java)

```bash
./mvnw -Dtest=ArraysEMatrizesTest test
```

## Exercício

Faça uma cópia independente de uma matriz, preservando o comprimento de cada linha.

Resultado esperado. Alterar a primeira célula da cópia não modifica a matriz original.

[Solução em `copiarMatriz`](ArraysEMatrizes.java#L45) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/fundamentos/arrays/ArraysEMatrizesTest.java#L20)
