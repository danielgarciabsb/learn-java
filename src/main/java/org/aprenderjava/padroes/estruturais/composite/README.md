# Composite

Trata aulas e grupos de aulas através da mesma interface. Cada Aula devolve a própria duração. Um Grupo é composto de outros elementos e soma suas durações de forma recursiva.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Composite para tratar elementos individuais e grupos com a mesma operação. Num explorador de arquivos, arquivos e pastas podem oferecer `tamanho()`. Um arquivo informa seu tamanho, e uma pasta agrega o tamanho dos filhos, inclusive de outras pastas.

## Como funciona

Folhas e grupos implementam o mesmo contrato. Uma folha calcula o próprio resultado. Um grupo aplica a operação aos filhos e agrega seus resultados, e cada filho pode ser outro grupo. Isso torna a chamada uniforme em qualquer nível, desde que a estrutura mantenha a forma de árvore.

## Exemplos

Um grupo com aulas de 10 e 20 minutos dura 30.

**Atenção.** Uma hierarquia com ciclos faria a operação recursiva continuar indefinidamente.

- [Código dos exemplos](Composite.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/composite/CompositeTest.java)

```bash
./mvnw -Dtest=CompositeTest test
```

## Exercício

Monte um grupo que contém outro grupo e prove que qualquer nível pode fornecer duração.

Resultado esperado. Uma aula de 5 e o grupo de 30 somam 35.

[Solução em `somarGrupos`](Composite.java#L25) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/composite/CompositeTest.java#L19)
