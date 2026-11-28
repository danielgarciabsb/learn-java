# Formatação compacta de números

Usa NumberFormat para apresentar magnitudes em um locale conhecido. A forma compacta é útil para leitura e arredonda os valores exibidos. Use Locale e Style fixos quando o texto fizer parte de uma apresentação repetível.

A formatação compacta foi incluída no Java 12.

## Para que serve

Use formatação compacta em espaços reduzidos, como cartões de um painel que mostram milhares de visitas. Se o usuário precisar comparar valores exatos ou exportar os dados, mantenha o número original disponível para essa operação.

## Como funciona

`NumberFormat` combina os padrões da localidade com o estilo curto ou longo. A magnitude do valor determina o padrão aplicado, e a configuração de frações limita o que aparece no texto. Um resultado como `1.5K` é uma representação arredondada para exibição, então guarde o valor original para cálculos ou comparações.

## Exemplos

Em inglês dos EUA, 1500 com uma casa decimal aparece como 1.5K.

**Atenção.** A representação compacta perde precisão e depende do locale. Preserve o número original para cálculos.

- [Código dos exemplos](NumerosCompactos.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/modernos/numeroscompactos/NumerosCompactosTest.java)

```bash
./mvnw -Dtest=NumerosCompactosTest test
```

## Exercício

Use o estilo longo para apresentar 2 000 000 por extenso na mesma localidade.

Resultado esperado. O valor exibido é 2 million.

[Solução em `formatoLongo`](NumerosCompactos.java#L28) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/modernos/numeroscompactos/NumerosCompactosTest.java#L19)
