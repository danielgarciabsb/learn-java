# Datas, relógios e fusos

Trabalha com java.time e separa data civil, instante e fuso. LocalDate representa um dia sem hora. Instant representa uma posição na linha do tempo. ZonedDateTime aplica regras de fuso que podem mudar o deslocamento do relógio ao longo do ano.

A API java.time chegou no Java 8.

## Para que serve

Use `LocalDate` para um prazo expresso como dia do calendário, `Instant` para registrar o momento de um evento e um fuso como `Europe/Lisbon` para apresentá-lo na hora local. Injetar um `Clock` ajuda a testar regras como o vencimento de uma assinatura sem depender do relógio real.

## Como funciona

`Instant` identifica um ponto na linha do tempo. `ZonedDateTime` combina instante, data, hora e regras do fuso. A diferença aparece quando o relógio local adianta ou atrasa. Operações com `LocalDate`, como `plusDays(1)`, avançam pelo calendário civil. Um `Clock` define de onde vêm o instante atual e o fuso usados no cálculo.

## Exemplos

Em Lisboa, 2024-03-31T01:30:00Z corresponde a 02:30 no início do horário de verão.

**Atenção.** Somar um dia civil e somar 24 horas pode dar horários locais diferentes na transição do fuso.

- [Código dos exemplos](DatasEFusos.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/apis/datas/DatasEFusosTest.java)

```bash
./mvnw -Dtest=DatasEFusosTest test
```

## Exercício

Calcule a data local amanhã usando um Clock fornecido pelo chamador.

Resultado esperado. Para o relógio fixado em 2024-03-31T23:30:00Z no fuso de Lisboa, amanhã é 2 de abril.

[Solução em `amanha`](DatasEFusos.java#L30) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/apis/datas/DatasEFusosTest.java#L27)
