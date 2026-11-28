# Visitor

Acrescenta operações a tipos diferentes usando duplo despacho. Aula e Questionario chamam no Visitante a sobrecarga que corresponde ao seu próprio tipo. As operações ficam nas implementações do visitante.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Visitor quando um conjunto de tipos é bem definido e você quer acrescentar operações que tratam cada tipo de maneira própria. Uma árvore de expressões pode receber um visitante para imprimir os nós e outro para avaliá-los. Cada nó encaminha a chamada ao método correspondente ao seu tipo.

## Como funciona

O código chama `aceitar()` pelo tipo comum do item, e a implementação concreta chama a sobrecarga `visitar()` correspondente a seu tipo. Essa sequência forma o duplo despacho. Outro visitante pode executar uma nova operação sobre todos os itens. Acrescentar um tipo de item implica atualizar as sobrecargas do contrato e os visitantes existentes.

## Exemplos

O visitante de duração soma 10 minutos de aula e 6 minutos de questionário.

**Atenção.** É simples acrescentar uma operação. Acrescentar um elemento exige atualizar a interface e os visitantes existentes.

- [Código dos exemplos](Visitor.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/visitor/VisitorTest.java)

```bash
./mvnw -Dtest=VisitorTest test
```

## Exercício

Adicione um visitante que gere descrições diferentes por tipo.

Resultado esperado. Os rótulos resultantes são Aula: Java e Perguntas: 3.

[Solução em `listarDescricoes`](Visitor.java#L25) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/visitor/VisitorTest.java#L21)
